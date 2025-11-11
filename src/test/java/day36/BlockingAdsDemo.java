package day36;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BlockingAdsDemo {

	public static void main(String[] args) {


        ChromeOptions options=new ChromeOptions();
		
		//String extensionpath ="C:\\Users\\rahib\\Mazhar-workspace\\Automation\\AutomationFiles\\CRX files\\Ad-Blocker-Stands-AdBlocker-Chrome-Web-Store.crx";
		
	    options.addArguments("--load-extension=C:\\Users\\rahib\\Mazhar-workspace\\Automation\\AutomationFiles\\CRX files\\Ad-Blocker-Stands-AdBlocker-Chrome-Web-Store.crx");
	
		WebDriver driver=new ChromeDriver(options);
		
		driver.get("https://text-compare.com/");

	}

}
