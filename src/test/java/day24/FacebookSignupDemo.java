package day24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookSignupDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/reg/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		// Click on sign-up button from parent node
		//driver.findElement(By.xpath("//div[@id='reg_form_box']/child::div[11]/button")).click();
		//driver.findElement(By.xpath("//button[contains(@id,'u')]")).click();
		
		// Locate first Name field from Sign up button
		//WebElement firstName=driver.findElement(By.xpath("//button[contains(@id,'u_0_8']/parent::*/parent::*/child::div[1]/div/div[1]"));
		//firstName.sendKeys("Baburao");
		
		//Locate Surname field using Female radio button
		// //label[normalize-space()='Female']/ancestor::div[2]/div[1]/div/div[2]
		
		driver.findElement(By.xpath("(//input[@id='sex'])[1]/ancestor::div[2]/div[1]/div/div[2]")).sendKeys("Ganpat Rao");
		//driver.findElement(By.xpath("//div[text()='First name']")).click();
		
		// from amazon.com find the xpath for Hello Sign in from search text box
		// //input[@id='twotabsearchtextbox']/following:: span[contains(text(), 'Hello, sign in')]
		// Finding the navigation link registry which is part of menu bar
		// //div[@id='nav-xshop']/descendant:: a[contains(text(),'Registry')]

	}

}
