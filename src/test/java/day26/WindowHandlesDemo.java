package day26;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlesDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		//clicking a link with will open in a new window tab
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
	
		Set<String> winID=driver.getWindowHandles();
		
		for(String win : winID)
		{
			System.out.println(driver.switchTo().window(win).getTitle());
		}

	}

}
