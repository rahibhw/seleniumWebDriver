package day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		System.out.println(driver.findElements(By.cssSelector(".dropdown")).size());
		
		//driver.findElement(By.cssSelector("input.form-control ")).sendKeys("Mobile");
		//driver.findElement(By.cssSelector("input.form-control[type= 'text']")).sendKeys("mobile");
		
		driver.findElement(By.cssSelector("input[name=\"search\"]")).sendKeys("Mobile");
		driver.findElement(By.cssSelector(".fa-search")).click();
		
		//driver.close();
		driver.quit();
	}

}
