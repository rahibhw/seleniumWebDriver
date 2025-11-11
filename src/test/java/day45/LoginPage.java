package day45;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	//Constructor 
	
	LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//Locator 
	By txt_Username = By.xpath("//input[@placeholder='Username']");
	By txt_password = By.xpath("//input[@placeholder='Password']");
	By btn_Login =    By.xpath("//button[text()=' Login ']");
	
	// action methods on Locator (Should be public)
	
	public void setUserName(String user)
	{
		driver.findElement(txt_Username).sendKeys(user);
	}
	
	public void setPassword(String password)
	{
		driver.findElement(txt_password).sendKeys(password);
	}
	
	public void clickLogin()
	{
		driver.findElement(btn_Login).click();
	}

}
