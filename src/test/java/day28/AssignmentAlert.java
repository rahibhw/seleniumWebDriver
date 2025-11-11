package day28;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentAlert {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver ();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://mypage.rediff.com/login/dologin");
		
		driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
		
		driver.switchTo().alert().accept();

	}

}
