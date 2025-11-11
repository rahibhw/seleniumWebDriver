package day37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementInside3NestedDom {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://dev.automationtesting.in/shadow-dom");
		driver.manage().window().maximize();
		
		SearchContext shadow0=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000); // As the DOMs will be loaded step by step (Web Technology ) we need to wait for sometime otherwise due to script speed the locator unable to catch the element
		SearchContext shadow1=shadow0.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);
		SearchContext shadow2=shadow1.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);
		WebElement multiNestedDomEle=shadow2.findElement(By.cssSelector("#multi-nested-shadow-root"));
		
		System.out.println(multiNestedDomEle.getText());

	}

}
