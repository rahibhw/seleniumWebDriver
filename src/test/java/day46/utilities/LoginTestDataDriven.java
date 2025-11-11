package day46.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTestDataDriven {

	@Test(dataProvider = "loginData", dataProviderClass = DataProviders.class)
	public void verify_login(String email, String pwd, String exp) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Login")).click();

		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();

		if (exp.equalsIgnoreCase("valid")) {

			boolean targetPage = driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed();

			if (targetPage == true) {
				System.out.println("Test is passed");
				driver.findElement(By.xpath("//div[@class='list-group']//a[text()='Logout']")).click();
				Assert.assertTrue(true);
			} else {
				Assert.assertTrue(false);
			}
		}
		if (exp.equalsIgnoreCase("invalid"))

		{
			try {
				boolean targetPage = driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed();
				if (targetPage == true) {
					driver.findElement(By.xpath("//div[@class='list-group']//a[text()='Logout']")).click();
					Assert.assertTrue(false);
				} else {
					Assert.assertTrue(true);
				}
			} catch (Exception e) {
				System.out.println("Exception occured " + e.getMessage());
			}
		}

		driver.close();

	}

}
