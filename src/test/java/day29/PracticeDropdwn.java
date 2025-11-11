package day29;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeDropdwn {

	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[@id='withOptGroup']")).click();
		
		//driver.findElement(By.xpath("//div[@class=' css-1s9izoc']//div[contains(@class,'option')][contains(text(),'Mrs.')]")).click();
		
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//div[@class =' css-1s9izoc']//div[text()='Group 1, option 1']")).click();
		
		

	}

}
