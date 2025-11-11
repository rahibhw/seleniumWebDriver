package day31;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTableDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		
		//No of rows in the table 
		int rows= driver.findElements(By.xpath("//table[@class='table table-striped']//tbody//tr")).size();
		
		// Get one particular value 
		
		String s = driver.findElement(By.xpath("//table[@class='table table-striped']//tbody//tr[1]//td[2]")).getText();
		System.out.println(s);
		
		// Scenario is - check the chrome CPU value from the table and compare from the bottom yellow box
		String cpuLoad = null;
		for (int r=1; r<= rows; r++)
		{
			WebElement name = driver.findElement(By.xpath("//table[@class='table table-striped']//tbody//tr["+r+"]//td[1]"));
			if (name.getText().equals("Chrome"))
			{
				cpuLoad = name.findElement(By.xpath("following-sibling::*[contains(text(),'%')]")).getText();
				break;
			}
		}
		
		String cpuValue= driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
		
		if(cpuValue.contains(cpuLoad))
		{
			System.out.println("Cpu load is equal");
		}
		else
		{
			System.out.println("Cpu load is not equal");
		}

	}

}
