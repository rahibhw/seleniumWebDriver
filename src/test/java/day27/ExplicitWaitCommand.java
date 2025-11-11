package day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitCommand {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Declaration of Explicit wait
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		// Without wait or sleep - scripts will be too fast and immediately will look for the element and leads to NoSuchElementException
		//Thread.sleep(5000);
		
		WebElement inputName =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder ='Username']")));
		//driver.findElement(By.xpath("//input[@placeholder ='Username']")).sendKeys("admin");
		inputName.sendKeys("admin");
		
		WebElement inputPassWord=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		inputPassWord.sendKeys("admin123");
		
		WebElement loginButton= wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".orangehrm-login-button")));
		loginButton.click();
		
		driver.quit();
		

	}

}
