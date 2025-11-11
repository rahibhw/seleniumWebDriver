package day43;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamUsingXmlDemo {

	WebDriver driver;

	@BeforeClass()
	@Parameters({"browser","url"})
	void setup(String br, String url) {	

        switch(br.toLowerCase())
        {
        case "chrome" : driver= new ChromeDriver(); break;
        case "edge"   : driver = new EdgeDriver();break;
        default : System.out.println("Invalid browser");return; 
        }
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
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

	@DataProvider(name = "dp", indices= {0,4}) // to take data only from 0th and 4th index
	Object[][] sendData() {
		Object data[][] = {

				{ "abc@gmail.com", "abc123" }, { "xyz@gamil.com", "bcs@453" }, { "mnp@yahoo.com", "tepp@2091" },
				{ "mcp@yahoo.com", "tepp@21" }, { "rahibhw1@gmail.com", "Mom@1966" } };
		return data;
	}

}
