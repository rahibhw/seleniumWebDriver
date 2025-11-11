package day32;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerWithSendKeysMethodDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement startDatePicker =driver.findElement(By.xpath("//input[@id='start-date']"));
		startDatePicker.sendKeys("24/06/2016");
		
		WebElement endDatePicker = driver.findElement(By.xpath("//input[@id='end-date']"));
		endDatePicker.sendKeys("24/10/2024");

	}

}
