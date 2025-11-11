package day36;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionInAutomatedBrowser {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		
		//File file = new File("C:\\Users\\rahib\\Mazhar-workspace\\Automation\\AutomationFiles\\SelectorsHub-Chrome-Web-Store.crx");
		//options.addExtensions(file);
		
		//options.addArguments("--load-extension=C:\\Users\\rahib\\Mazhar-workspace\\Automation\\AutomationFiles\\CRX files\\SelectorsHub-Chrome-Web-Store");
		String folderpath = "C:\\Users\\rahib\\Mazhar-workspace\\Automation\\AutomationFiles\\CRX files\\SelectorsHub-Chrome-Web-Store";
		
		options.addArguments("--load-extension="+folderpath);
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://text-compare.com/");
		
        
	}

}
