package day46.utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScreenshotDemo {
	
	@Test
	public void captureScreen()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		//SimpleDateFormat timestamp = new SimpleDateFormat("YYYYMMDD : HH:MM:SS");

		//Date dt = new Date();

		//String stamp = timestamp.format(dt);
		
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot ts =(TakesScreenshot) driver;
		
		File source = ts.getScreenshotAs(OutputType.FILE);
		
		String target = ".\\screenshots\\captureScreen -"+timeStamp+ ".png";
		
		File targetFile = new File(target);
		
		source.renameTo(targetFile);
		
		driver.close();
	}

}
