package day33;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement source = driver.findElement(By.xpath("//p[contains(text(), 'Drag me')]"));
		WebElement target = driver.findElement(By.xpath("(//div[@id='droppable'])[1]"));
		
		Actions act = new Actions(driver);
		act.dragAndDrop(source, target).perform();
		
	
		
	

	}

}
