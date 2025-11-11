package day20;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/*
Test case
-------
1) Launch browser (chrome)
2) Open URL  https://tutorialsninja.com/demo/
3) Validate title should be   "Your Store"
4) close browser

*/

public class FirstAutomationCode {

	public static void main(String[] args) {
		
		//ChromeDriver driver = new ChromeDriver (); // This steps will invoke chromeDriver constructor which will open the browser
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/"); // to open the URL
		
		//get title of the webpage
		String title=driver.getTitle();
		
		if(title.equals("Your Store"))
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		// finding/locating a webElement in the web page by locator (name)
		driver.findElement(By.name("search")).sendKeys("mac");
		
		List<WebElement> list = driver.findElements(By.tagName("a"));
		
		int noOfLinks= list.size();
		System.out.println(noOfLinks);
		
	//closing the browser 
		//driver.close();
		driver.quit();
		
		
		

	}

}
