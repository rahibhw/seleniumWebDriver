package day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.google.common.base.Function;

public class FluentWaitDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		// ... inside a class or method where 'driver' is initialized
       // Declaration of Fluent Wait
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
		    .withTimeout(Duration.ofSeconds(10)) // Maximum wait time
		    .pollingEvery(Duration.ofSeconds(2)) // Polling interval
		    .ignoring(NoSuchElementException.class); // Exception to ignore during polling
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		// Using the Fluent Wait
		WebElement element = wait.until(new Function<WebDriver, WebElement>() {
		    public WebElement apply(WebDriver driver) {
		        return driver.findElement(By.xpath("//input[@placeholder ='Username']")); // Condition to wait for
		    }
		});

        element.sendKeys("admin");
	}

}
