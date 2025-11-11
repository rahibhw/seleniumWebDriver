package day33;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionVsActionsDemo {

	public static void main(String[] args) {
		
        WebDriver driver=new ChromeDriver();
		
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		
		WebElement clickelement =driver.findElement(By.xpath("//span[text()='right click me']"));
		
		WebElement copyele = driver.findElement(By.xpath("//span[text()='Copy']"));
		Actions act = new Actions (driver);
		
	    Action myAction=act.contextClick(clickelement).build(); //building/creating an action and storing into Action interface variable
		
	    myAction.perform();  //we are performing/completing action
		
		
		
		
		
		

	}

}
