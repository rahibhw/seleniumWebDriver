package day34;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class LinkInNewTab {

	public static void main(String[] args) {
		
        WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		WebElement link =driver.findElement(By.linkText("Register"));
		
		Actions act = new Actions(driver);
		// Opening the link in new Tab - CTRL+click on link
		act.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).perform();
		// This will generate window ids which will be converted into ArrayList in below step
		ArrayList<String> ids = new ArrayList<String>(driver.getWindowHandles());
		// ids.get[1] will give the id of second window and below step will switch to 2nd window
		driver.switchTo().window(ids.get(1));
		
		WebElement male_rd=driver.findElement(By.xpath("//input[@id='gender-male']"));
		
		//male_rd.click();
		act.click(male_rd).perform();

	}

}
