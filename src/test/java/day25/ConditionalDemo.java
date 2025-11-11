package day25;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed()
		
		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println("Logo display status : "+logo.isDisplayed());
		
		//isEnabled()
		
		boolean inputboxStatus = driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		System.out.println("First user name box enabled : "+ inputboxStatus);
		
		//isSelected() - returns true of false based on a element is selected or not
		
		boolean newsLetter= driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
		System.out.println("NewsLetter check box is selected : "+newsLetter);
		
		//before selecting male radio button
		System.out.println("Before Selecting the radio button of male field");
		System.out.println(driver.findElement(By.xpath("//input[@id = 'gender-male']")).isSelected());
		
		//After selecting the male radio Button
		driver.findElement(By.xpath("//input[@id = 'gender-male']")).click();
		System.out.println(driver.findElement(By.xpath("//input[@id = 'gender-male']")).isSelected());

	}

}
