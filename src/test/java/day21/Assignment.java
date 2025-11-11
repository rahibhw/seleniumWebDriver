package day21;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		List<WebElement>el = driver.findElements(By.className("nav-item"));
		System.out.println(el.size());
		
		// Click on any Web Element using Link text
		//driver.findElement(By.linkText("Laptops")).click();
		
		//List<WebElement> elem=driver.findElements(By.className("hrefch"));
		//System.out.println(elem.size());
		
		
		//driver.findElement(By.partialLinkText("Monit")).click();
		
		// Using class name
		List<WebElement>em = driver.findElements(By.className("card-title"));
		System.out.println(em.size());
		
		//driver.findElement(By.cssSelector(".card-title")).click();

		//driver.findElement(By.linkText("Samsung galaxy s6")).click();
		driver.findElement(By.partialLinkText("galaxy s6")).click();
	}

}
