package day30;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTableDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		
		int rows = driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();
		int col = driver.findElements(By.xpath("//table[@class='table']//th")).size();
		
		// 2. Find all the price elements
		//List<WebElement> priceElements=driver.findElements(By.xpath("//table[@class='table']//tr//td[6]"));
		Thread.sleep(5000);
		for(int r=1; r<=rows; r++)
		{
			String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
			if(price.equals("$200.98"))
			{
				driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[1]//input")).click();
			}
		}
		
		driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
		
		Thread.sleep(5000);
		WebElement thnkNote =driver.findElement(By.xpath("//h1[normalize-space()='Thank you for your purchase today!']"));
		
		if(thnkNote.isDisplayed())
		{
			System.out.println("Test Passed");
		}
		
	

		
	}

}
