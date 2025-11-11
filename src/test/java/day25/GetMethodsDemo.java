package day25;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethodsDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		//get(url) - opens the url on the current browser window
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		//getTitle() - returns title of the page
		System.out.println(driver.getTitle());
		
		//getCurrentUrl() - returns URL of the page
		System.out.println(driver.getCurrentUrl());
		
		//getPageSource()- returns source code of the page
		//System.out.println(driver.getPageSource());
		
		//getWindowHandle() - returns ID of the single Browser window
		
		String windID=driver.getWindowHandle();
		System.out.println("Window id is : "+windID);
		
	
		
		//getWindowHandles() - return ID's of parent and child/s browser window 
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		
		Set<String> win=driver.getWindowHandles();
		
		for(String x :win)
		{
			System.out.println("WindowID : "+x);
			String title = driver.getTitle();
			if(title.equals("Human Resources Management Software | HRMS | OrangeHRM"))
			{
				driver.switchTo().window(x);

				driver.close();
			}
			
		}

	}

}
