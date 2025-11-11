package day40;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SecondTestNgTest {
	WebDriver driver;
	WebDriverWait wait;
	
	@Test(priority=1)
	void openApp() throws InterruptedException
	{
		driver=new ChromeDriver();
		wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		wait.until(ExpectedConditions.titleContains("OrangeHRM"));
		driver.manage().window().maximize();
		
	}
	@Test(priority=2)
	void logoVisible() throws InterruptedException
	{
		WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='orangehrm-login-branding']//img")));
		//WebElement logo =driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']/img"));
		if(logo.isDisplayed())
		{
			System.out.println("The logo test is successful");
		}
		else
		{
			System.out.println("Logo is not visible on the page");
		}
	}
	@Test(priority=3)
	void loginApp() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		
		Thread.sleep(3000);
	}
	@Test(priority=4)
	void logout()
	{
		driver.quit();
	}

}
