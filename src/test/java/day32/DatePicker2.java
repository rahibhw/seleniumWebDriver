package day32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePicker2 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		String year = "2015";
		String month = "Apr";
		String date = "30";
				
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		
		//Select Year
		WebElement drpmain = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		drpmain.click();
		
		Select drp = new Select(drpmain);
		drp.selectByValue(year);
		
		//Select Month
		
		WebElement monthsdropdown = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		monthsdropdown.click();
		Select mdrp= new Select (monthsdropdown);
		mdrp.selectByVisibleText(month);
		
		//Select Date 
		
		List<WebElement>allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td/a"));

		for(WebElement dt:allDates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
	}

}
