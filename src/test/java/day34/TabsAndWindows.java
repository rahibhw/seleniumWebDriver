package day34;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");
		
		// From selenium 4 onwards - we can open new Window in Tab or complete new Window from the same webpage open from
		// previous page returned by driver.get(URL)
		
		//driver.switchTo().newWindow(WindowType.TAB); // this will open a new tab in the same window
		
		driver.switchTo().newWindow(WindowType.WINDOW); // this will open a complete new window
		driver.get("https://orangehrm.com/");
		

	}

}
