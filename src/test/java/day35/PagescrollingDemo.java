package day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PagescrollingDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js =(JavascriptExecutor) driver;
		
		//1) scroll down page by pixel number
		//js.executeScript("window.scrollBy(0,1500)");
		//System.out.println(js.executeScript("return window.pageYOffset;"));
	//  System.out.println(js.executeScript("return window.pageYOffset;")); //1500
		
		//2) scroll the page till element is visible
		/*
		WebElement element=driver.findElement(By.xpath("//strong[text()='Community poll']"));
		js.executeScript("arguments[0].scrollIntoView();", element);
		System.out.println(js.executeScript("return window.pageYOffset;"));  //2264 YOffset
		*/
		//3) scroll page till end of the page.
		
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;")); // it will scroll till end of the page offset 2447
		Thread.sleep(3000);
		// npw return back to original position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));

	}

}
