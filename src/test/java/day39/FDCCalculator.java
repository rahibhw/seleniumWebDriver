package day39;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FDCCalculator {
	// First take the total row count from utility file ( Data for this test case )
	// Read all the data from the file using for loop and getCellData method available in Util file
	// Pass the data into application webElements
	//Validation

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));		
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
        driver.manage().window().maximize();
        
        String file = System.getProperty("user.dir")+"\\data\\caldata.xlsx";
        String xlsheet = "Sheet1";
        
        int row =ExcelUtils.getRowCount(file,xlsheet);
        
        for(int i=1 ; i<=row; i++)
        {
        	//1) read data from excel
        	String principal = ExcelUtils.getCellData(file, xlsheet, i, 0);
        	String rateOfInterest=ExcelUtils.getCellData(file, xlsheet, i, 1);
        	String period1 = ExcelUtils.getCellData(file, xlsheet, i, 2);
        	String period2 = ExcelUtils.getCellData(file, xlsheet, i, 3);
        	String frequency = ExcelUtils.getCellData(file, xlsheet, i, 4);
        	String exp_maturity = ExcelUtils.getCellData(file, xlsheet, i, 5);
        	
        	//pass above data into application
        	driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(principal);
        	driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateOfInterest);
        	driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(period1);
        	
        	WebElement drp2 = driver.findElement(By.xpath("//select[@id='tenurePeriod']"));
        	Select drp_period = new Select(drp2);
        	drp_period.selectByVisibleText(period2);
        			
        	Select fredrp=new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
        			fredrp.selectByVisibleText(frequency);
        			
            driver.findElement(By.xpath("//div[@class='CTR PT15']//a[1]")).click();
            
            //Validation
            String act_maturity = driver.findElement(By.xpath("//span[@id='resp_matval']")).getText();
            
            if(Double.parseDouble(exp_maturity)==Double.parseDouble(act_maturity))
            {
            	System.out.println("Test Passed");
            	ExcelUtils.setCellData(file, xlsheet, i,7, "Passed");
            	ExcelUtils.fillGreenColorToCell(file, xlsheet, i,7);
            }
            else
			{
				System.out.println("Test failed");
				ExcelUtils.setCellData(file, xlsheet,i,7,"Failed");
				ExcelUtils.fillRedColorToCell(file, xlsheet,i,7);
			}
            Thread.sleep(3000);
            driver.findElement(By.xpath("//div[@class='CTR PT15']//a[2]")).click();
        			
        }
        driver.quit();
	}

}
