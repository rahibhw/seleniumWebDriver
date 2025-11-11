package day35;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement inputbox=driver.findElement(By.xpath("//input[@id='name']"));
		
		WebElement emailbox = driver.findElement(By.xpath("//input[@id='email']"));
		
		// passing the text into inputbox - alternate of sendKeys()
		JavascriptExecutor js = (JavascriptExecutor)driver; 
		
		js.executeScript("arguments[0].setAttribute('value','John')", inputbox);
		
		js.executeScript("arguments[0].setAttribute('value','abc@xyz.com')", emailbox);
		
		// clicking on element - alternate of click()
		WebElement radiobtn = driver.findElement(By.xpath("//input[@id='male']"));
		
		js.executeScript("arguments[0].click()", radiobtn);


	}

}
