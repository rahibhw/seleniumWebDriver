package day31;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTable2Demo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		int rows = driver.findElements(By.xpath("//table[@id='taskTable']//tbody[@id='rows']//tr")).size();
		
		String netSpeed = null;
		for(int r =1; r<=rows; r++)
		{
			WebElement name =driver.findElement(By.xpath("//table[@id='taskTable']//tbody[@id='rows']//tr["+r+"]//td[1]"));
			if(name.getText().equals("Chrome"))
			{
				netSpeed=name.findElement(By.xpath("following-sibling::*[contains(text(),'Mbps')]")).getText();
				System.out.println(netSpeed);
				break;
			}
		}
		
		String bottonText = driver.findElement(By.xpath("//div[@id='displayValues']//p[contains(text(),'Network speed')]")).getText();
	     System.out.println(bottonText);
	     if(bottonText.contains(netSpeed))
	     {
	    	 System.out.println("Values are matching");
	     }
	     else {
	    	 System.out.println("Values mismatch");
	     }
	}

}
