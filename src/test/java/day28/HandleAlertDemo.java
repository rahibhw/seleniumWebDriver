package day28;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlertDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		// Simple Alert with OK button
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click(); // this will open the alert
		
		Alert myalert = driver.switchTo().alert();
		myalert.accept();
		WebElement text = driver.findElement(By.xpath("//p[contains(text(), 'successfully clicked')]"));
		String msg = text.getText();
		
		if(msg.contains("successfully clicked"))
		{
			System.out.println("Test is passed");
		}
		else 
		{
			System.out.println("Test failed");
		}
		
		

	}

}
