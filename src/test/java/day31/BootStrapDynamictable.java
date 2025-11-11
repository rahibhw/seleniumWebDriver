package day31;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootStrapDynamictable {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers");
		driver.manage().window().maximize();
		
		WebElement userName=driver.findElement(By.xpath("//input[@name='username']"));
		userName.clear();
		userName.sendKeys("admin");
		
		WebElement pwd = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		pwd.clear();
		pwd.sendKeys("admin123");
		
		WebElement loginButton = driver.findElement(By.xpath("//button[contains(@class,'orangehrm-login-button')]"));
		loginButton.click();
		
		
	   
		WebElement admin= driver.findElement(By.xpath("//span[normalize-space()='Admin']"));
		admin.click();
		Thread.sleep(5000);
		// Number of column in the table 
		//int col = driver.findElements(By.xpath("//div[@role='table']//div[@role='columnheader']")).size();
		
		// //div[@role='rowgroup']//div[@class='oxd-table-card']
		// total row count including header - //div[@role='table']//div[@role='row']
		
		// Complete xpath of Table element including each row and each cell
	//	//div[@class='oxd-table']//div[@class='oxd-table-body']//div[@class='oxd-table-card']//div[@role='cell']
		int row = driver.findElements(By.xpath("//div[@class='oxd-table-body']/div")).size();
	    System.out.println("Number of row : "+row);
	    
	  for(int r=1; r<=row; r++)
	  {
		 String userText = driver.findElement(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']["+r+"]//div//div[2]//div")).getText();
	     String userRole = driver.findElement(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']["+r+"]//div//div[2]//div")).getText();
	  
	     System.out.println(userText+"\t"+userRole);
	  }
	}

}
