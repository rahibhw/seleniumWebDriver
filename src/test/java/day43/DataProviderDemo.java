package day43;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {

	WebDriver driver;

	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
	}

	@Test(dataProvider = "dp")
	void checkLogin(String email, String password) {
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Login")).click();

		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	}

	@AfterClass
	void tearup() {
		driver.quit();
	}

	@DataProvider(name = "dp", indices= {0,4})
	Object[][] sendData() {
		Object data[][] = {

				{ "abc@gmail.com", "abc123" }, { "xyz@gamil.com", "bcs@453" }, { "mnp@yahoo.com", "tepp@2091" },
				{ "mcp@yahoo.com", "tepp@21" }, { "rahibhw1@gmail.com", "Mom@1966" } };
		return data;
	}

}
