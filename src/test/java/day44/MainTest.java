package day44;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(value=day44.ListenerDemo.class)

// or @Listeners(day46.MyListener.class)
public class MainTest {

	WebDriver driver;

	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1)
	void testLogo() throws InterruptedException
	{
		boolean status = driver.findElement(By.linkText("Qafox.com")).isDisplayed();
		
		//Assert.assertEquals(status, true);
		Assert.assertTrue(false);
		Thread.sleep(2000);
	}
	
	@Test(priority=2, dependsOnMethods="testLogo")
	void checkPageTitle()
	{
		Assert.assertEquals(driver.getTitle(), "Your Store");
	}

	@Test(priority=3)
	void checkLogin() {
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Login")).click();

		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("rahibhw1@gmail.com");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Mom@1966");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	}

	@AfterClass
	void tearup() {
		driver.quit();
	}



}
