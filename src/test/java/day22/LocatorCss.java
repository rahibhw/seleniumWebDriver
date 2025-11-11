package day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorCss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//tag id      tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-Shirts");
		
		//tag class  tag.class
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector(".search-box-text")).sendKeys("T-Shirts");
		
		// tag attribute  tag[attribute = 'value']
		// driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("T-Shirts");
// In java Double quotes inside double quotes should be written like below ("\"Samir\""	)	
		driver.findElement(By.cssSelector("input[placeholder=\"Search store\"]")).sendKeys("T-Shirts");
		
		//tag class attribute - Sometimes multiple elements can have same tag and class name so differentiate them using attribute
		//driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("T-Shirts");
		//driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("T-Shirts");

	}

}
