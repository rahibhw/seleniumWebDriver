package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		//Xpath with single attribute
		//driver.findElement(By.xpath("//input[@name='search']")).sendKeys("Shirts");
		
		//xpath with multiple attribute
		//driver.findElement(By.xpath("//button[@type='button' and @data-toggle='collapse']")).click();
		//driver.findElement(By.xpath("//input[@name='search'] [@placeholder='Search']")).sendKeys("Shirts");
		
		//xpath with 'and'  'or'  operator
		//driver.findElement(By.xpath("//input[@name='search' and @placeholder='Search']")).sendKeys("Shirts");
		//driver.findElement(By.xpath("//input[@name='search' or @placeholder='Search']")).sendKeys("Shirts");
		
		//xpath with text() - inner text
		//driver.findElement(By.xpath("//a[text()='Cameras']")).click();
		//System.out.println(driver.findElement(By.xpath("//*[text()='Featured']")).isDisplayed());
		//System.out.println(driver.findElement(By.xpath("//*[text()='Featured']")).getText());
		
		//xpath with contains()
		//Search
		//driver.findElement(By.xpath("//*[contains(@name, 'sea')]")).sendKeys("Shirts");
		
		//xpath with starts-with
		driver.findElement(By.xpath("//input[starts-with(@name,'sea')]")).sendKeys("Shirt");
		
		//chianed xpath
		
		boolean status=driver.findElement(By.xpath("//div[@id='logo']/h1/a")).isDisplayed();
		System.out.println(status);

	}

}
