package day45;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactoryDemo {
	
	WebDriver driver;
	
	//Constructor 
	
	LoginPageFactoryDemo(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this); // MANDATORY
	}
	
	//Locator 
	/*By txt_Username = By.xpath("//input[@placeholder='Username']");
	By txt_password = By.xpath("//input[@placeholder='Password']");
	By btn_Login =    By.xpath("//button[text()=' Login ']");
	*/
	@FindBy(xpath="//input[@placeholder='Username']") WebElement txt_username;
	@FindBy(xpath="//input[@placeholder='Password']") WebElement txt_password;
	//@FindBy(xpath="//button[text()=' Login ']") WebElement btn_login;
	@FindBy(how=How.XPATH, using="//button[text()=' Login ']") WebElement btn_login;
	// action methods on Locator (Should be public)
	
	public void setUserName(String user)
	{
		txt_username.sendKeys(user);
	}
	
	public void setPassword(String password)
	{
		txt_password.sendKeys(password);
	}
	
	public void clickLogin()
	{
		btn_login.click();
	}

}
