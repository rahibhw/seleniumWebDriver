package day36;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenshotDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		// Taking full page screenshot ( whatever is displayed in webpage after launching the application )
	
		TakesScreenshot ts = (TakesScreenshot)driver;
		File sourcefile =ts.getScreenshotAs(OutputType.FILE);
		
		//File targetfile = new File("C:\\Users\\rahib\\Mazhar-workspace\\Automation\\seleniumwebdriver\\screenshots\\full.png");
		File targetfile = new File(System.getProperty("user.dir")+"\\screenshots\\full.png");
		sourcefile.renameTo(targetfile);
		
		/*
		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		File sourcefile = logo.getScreenshotAs(OutputType.FILE);
		File targetfile = new File(System.getProperty("user.dir")+"\\screenshots\\logo.png");
		sourcefile.renameTo(targetfile);
		*/
		driver.quit();
	}

}
