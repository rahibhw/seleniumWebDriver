package day37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleSVGElements {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement circleSVGelement = driver.findElement(By.xpath("//*[name()='circle' and contains(@cx,'15')]"));
		
		if(circleSVGelement.isDisplayed())
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test failed");
		}

	}

}
