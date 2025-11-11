package day34;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardEventDemo {

	public static void main(String[] args) {
		////textarea[@id='inputText1']  https://text-compare.com/
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		WebElement textArea1 = driver.findElement(By.xpath("//textarea[@id='inputText1']"));
		textArea1.sendKeys("Welcome");
		
		//Selecting all the text value from text 1 area (ctrl+A)
		act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		// Copy all the text from this text area1 ctrl+C
		act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		// clicking on Tab button to shift to second box
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		// CTRL+V into the second text box
		act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		/*
		//Ex: Ctrl+shift+A - How to achieve this using keyboard action
		act.keyDown(Keys.CONTROL).keyDown(Keys.SHIFT).sendKeys("A").keyUp(Keys.SHIFT).keyUp(Keys.CONTROL).perform();
		
		//Ex: Enter
		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		*/
		
		

	}

}
