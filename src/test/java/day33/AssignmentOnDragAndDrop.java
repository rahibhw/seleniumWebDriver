package day33;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AssignmentOnDragAndDrop {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		
		/*if( driver.findElement(By.xpath("https://demo.guru99.com/test/drag_drop.html")).isDisplayed())
		{
			driver.findElement(By.xpath("https://demo.guru99.com/test/drag_drop.html")).click();
		}*/
		
		WebElement source1 = driver.findElement(By.xpath("//a[contains(text(),'BANK')]"));
		WebElement source2 = driver.findElement(By.xpath("//div[@id='products']//div[1]//li[2]/a"));
		
		WebElement target1 = driver.findElement(By.xpath("//div[@id='shoppingCart1']"));
		WebElement target2 = driver.findElement(By.xpath("//div[@id='shoppingCart4']"));
		
		Actions act = new Actions(driver);
		act.dragAndDrop(source1, target1).dragAndDrop(source2, target2).perform();
		

	}

}
