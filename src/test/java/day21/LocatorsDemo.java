package day21;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		//Name locator
		//driver.findElement(By.name("search")).sendKeys("mac");
		
		// By ID
		//boolean status = driver.findElement(By.id("logo")).isDisplayed();
		//System.out.println(status);
		
		//linkText & partialLinkText   --  only for link
		//driver.findElement(By.linkText("Tablets")).click();
		//driver.navigate().back(); 
		
		//Using Partial Link text
		//driver.findElement(By.partialLinkText("Tab")).click();
		//driver.navigate().back();
		
		//Numbers of dropdown in header 
		List<WebElement> headersdropdown =driver.findElements(By.className("dropdown"));
		System.out.println(headersdropdown.size());
		/*
		 * for (WebElement e :headersdropdown) { System.out.println(e); }
		 */

		// tag name - Find numbers of links available in the page
		List<WebElement>totalLinks=driver.findElements(By.tagName("a"));
		System.out.println(totalLinks.size());
		
		// Calculate no of images in the web Page
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println(images.size());
		
		//findElement() Vs findElements()
		
				//WebElement ele=driver.findElement(By.id("xyz")); //NoSuchElementException
				
				List<WebElement> ele=driver.findElements(By.id("xyz")); // No exception 
				System.out.println(ele.size()); // it will return zero
	}

}
