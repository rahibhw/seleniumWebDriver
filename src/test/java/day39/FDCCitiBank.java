package day39;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FDCCitiBank {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		// First take the total row count from utility file ( Data for this test case )
		// Read all the data from the file using for loop and getCellData method available in Util file
		// Pass the data into application webElements
		//Validation
		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		driver.manage().window().maximize();
		
		WebElement amount =driver.findElement(By.xpath("//div[@class='mat-mdc-form-field-infix']//input[@formcontrolname='cdAmount']"));
		WebElement CdLength = driver.findElement(By.xpath("//div[@class='mat-mdc-form-field-infix']//input[@formcontrolname='cdLength']"));
        WebElement rateofIn= driver.findElement(By.xpath("//input[@id='mat-input-2']"));
        
		/*
		if(driver.findElement(By.xpath("//div[@id='onetrust-close-btn-container']")).isDisplayed())
		{
			driver.findElement(By.xpath("//div[@id='onetrust-close-btn-container']")).click();
		}
		*/
	    String file = System.getProperty("user.dir")+"\\data\\caldataCiti.xlsx";
		
		int rowCount= ExcelUtils.getRowCount(file, "Sheet1");
		
		for(int i=1; i<=rowCount; i++)
		{
			String depositAmount= ExcelUtils.getCellData(file, "Sheet1", i, 0);
			String length=  ExcelUtils.getCellData(file, "Sheet1", i, 1);
			String interest= ExcelUtils.getCellData(file, "Sheet1", i, 2);
			String compounding=ExcelUtils.getCellData(file, "Sheet1", i, 3);
			String total= ExcelUtils.getCellData(file, "Sheet1", i, 4);
			System.out.println("Interest value is : " +interest);
         //Passing data into application
	        amount.clear();
	        CdLength.clear();
	        rateofIn.clear();
	        Thread.sleep(3000);
	        amount.sendKeys(depositAmount);
	        CdLength.sendKeys(length);
	        Thread.sleep(2000);
	        rateofIn.sendKeys(interest);
	       
	       driver.findElement(By.xpath("//div[@class='mat-mdc-form-field-infix']//mat-select[@role='combobox']")).click();
	       
	       List<WebElement> options=  driver.findElements(By.xpath("//mat-option[@role='option']//span"));
	       
	       for(int j=1; j<=options.size();j++)
	       {
	    	   if(options.get(j).getText().equals(compounding))
	    	   {
	    		   options.get(j).click();
	    		   break;
	    	   }
	       }
	      
	       //driver.findElement(By.xpath("//span[@class='mdc-list-item__primary-text' and text()=' Compounded Monthly ']")).click();
	       driver.findElement(By.xpath("//button[@id='CIT-chart-submit']")).click();
	       String actualTotal =  driver.findElement(By.xpath("//span[@id='displayTotalValue']")).getText();
	      
	      if(actualTotal.equals(total))
	      {
	    	  System.out.println("Test is passed");
	    	  ExcelUtils.setCellData(file, "Sheet1", i, 6, "Passed");
	    	  ExcelUtils.fillGreenColorToCell(file, "Sheet1", i, 6);
	      }
	      else
	      {
	    	  System.out.println("Test is Failed");
	    	  ExcelUtils.setCellData(file, "Sheet1", i, 6, "Failed");
	    	  ExcelUtils.fillRedColorToCell(file, "Sheet1", i, 6);
	      }
	      
		}
		
		driver.quit();
	}

}
