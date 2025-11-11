package day37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowHostShadowRootDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://dev.automationtesting.in/shadow-dom");
		driver.manage().window().maximize();
		//This element is inside shadow dom which can't be accessed through XPath, use cssSelector for it.
		//1) This Element is inside single shadow DOM.
		SearchContext shadow0=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		String insideshadowdom =shadow0.findElement(By.cssSelector("#shadow-element")).getText();
		System.out.println(insideshadowdom);
		
		// nested shadow dom element - 2 shadow root and shadow host should be above the element
		
		//This Element is inside 2 nested shadow DOM.
		String cssSelectorForHost1 = "#shadow-root";
		String cssSelectorForHost2 = "#inner-shadow-dom";
		Thread.sleep(1000);
		
		SearchContext shadow1=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);
		SearchContext shadow2 = shadow1.findElement(By.cssSelector("inner-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);
		WebElement innershadowdomele =shadow2.findElement(By.cssSelector("#nested-shadow-element"));
		
		System.out.println(innershadowdomele.getText());
	}

}
