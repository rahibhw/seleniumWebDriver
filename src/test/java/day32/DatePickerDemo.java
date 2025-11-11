package day32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		String year = "2022";
		String month = "January";
		String date = "31";
		
		driver.switchTo().frame(0);
		// open the date picker first
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		//SelectFutureDate.setFutureDate(driver,year,month,date); // calling static method created in SelectFutureDate from the same package

		//SelectPastDate.setPastDate(driver,year,month,date); // setPastDate method is not static so we need to create object of SelectPastDate class and then call through the object
		//Cannot make a static reference to the non-static method setPastDate(WebDriver, String, String, String) from the type SelectPastDate
	 
		SelectPastDate pd = new SelectPastDate();
		pd.setPastDate(driver, year, month, date);
	
	}

}
