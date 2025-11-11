package day33;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickActionDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult");
		
		WebElement field1 = driver.findElement(By.xpath("//input[@id='field1']"));
		
		WebElement field2 = driver.findElement(By.xpath("//input[@id='field2']"));
		
		WebElement button = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		
		field1.clear();
		field1.sendKeys("Welcome to Selenium World");
		//Double click action on the button
		Actions act = new Actions(driver);
		//act.moveToElement(button).doubleClick().perform();
		act.doubleClick(button).perform();
		
		//validation : field2 should contains "Welcome to Selenium World"
		
		// Here getText method won't work since there is no inner text associated with the boxes so we need to capture the attribute values
		//String text = field2.getText();
		//System.out.println(text);
		
		String text = field2.getAttribute("value");
		
		if(text.equals("Welcome to Selenium World"))
		{
			System.out.println("Text copied ..");
		}
		else
		{
			System.out.println("Test not copied");
		}
		

	}

}
