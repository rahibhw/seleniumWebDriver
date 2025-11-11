package day36;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class HeadlessModeDemo {

	public static void main(String[] args) {
		//ChromeOptions options = new ChromeOptions();
		EdgeOptions options=new EdgeOptions();
		options.addArguments("--headless=new");
		
		WebDriver driver = new EdgeDriver(options);
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		driver.quit();
        
	}

}
