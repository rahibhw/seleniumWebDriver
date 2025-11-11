package day35;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		//select single file
		//driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\rahib\\Mazhar-workspace\\Automation\\AutomationFiles\\Text1.txt");

		//select multiple files
		String file1 = "C:\\Users\\rahib\\Mazhar-workspace\\Automation\\AutomationFiles\\Text1.txt";
		String file2 = "C:\\Users\\rahib\\Mazhar-workspace\\Automation\\AutomationFiles\\Text2.txt";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		
		int filesquantity=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		
		if(filesquantity==2)
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		
		List<WebElement> files = driver.findElements(By.xpath("//ul[@id='fileList']//li"));
		
		ArrayList<WebElement> list = new ArrayList<WebElement>(files);
		
		
       /* if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("Text1.txt") 
        		&& driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("Text2.txt"))
        {
        	System.out.println("Correct files are uploaded");
        }
        else
        {
        	System.out.println("Upload not successful");
        }
        */
		if(list.get(0).getText().equals("Text1.txt") && list.get(1).getText().equals("Text2.txt"))
		{
			System.out.println("Correct files are uploaded");
		}
		  else
	        {
	        	System.out.println("Upload not successful");
	        }
	}

}
