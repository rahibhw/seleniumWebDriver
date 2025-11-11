package day33;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverActionDemo {

	public static void main(String[] args) {
		
        WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		WebElement comp =driver.findElement(By.xpath("//a[text()='Computers ']"));
		
		//WebElement desktop = driver.findElement(By.linkText("Desktops"));
		WebElement desk = driver.findElement(By.xpath("//a[text()='Desktops ']"));
		
		Actions act = new Actions (driver);
		
		act.moveToElement(comp).moveToElement(desk).click().build().perform();
		
		
		

	}

}
