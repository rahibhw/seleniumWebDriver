package day26;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) throws MalformedURLException {
		
         WebDriver driver=new ChromeDriver();
		
		//driver.get("https://demo.nopcommerce.com/");  // accepts URL only in the string format
         // navigate method can accept the String or URL object both. Internally navigate().to() methods call get method.
         // functionality wise both are same 
         //URL myUrl = new URL("https://demo.nopcommerce.com/");
         //driver.navigate().to(myUrl);
         
        driver.navigate().to("https://demo.nopcommerce.com/");
 		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
 		System.out.println(driver.getTitle());
 		driver.navigate().back();
 		System.out.println(driver.getTitle());
 		driver.navigate().forward();



	}

}
