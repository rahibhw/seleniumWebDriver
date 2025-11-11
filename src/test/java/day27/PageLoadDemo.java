package day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageLoadDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		// Without wait or sleep - scripts will be too fast and immediately will look for the element and leads to NoSuchElementException
		//Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@placeholder ='Username']")).sendKeys("admin");
		
		

	}

}
