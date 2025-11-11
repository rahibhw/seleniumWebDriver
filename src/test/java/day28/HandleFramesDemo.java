package day28;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleFramesDemo {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		// Frame 1
		WebElement frame1 =driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
		
		driver.switchTo().defaultContent(); // Moving the driver instance to WebPage
		
		// frame 2
		WebElement frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("To Java Automation");
		
		driver.switchTo().defaultContent();
		
		//frame3
				WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
				driver.switchTo().frame(frame3);
				driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("programming");
				
				//swith to inner frame (part of frame3)
				// Since the driver is still focused on frame 3 we can simply route it to inner frame using switch command
				driver.switchTo().frame(0);
				driver.findElement(By.xpath("//div[@class='SG0AAe']//div[@id='i6']")).click();
				
				driver.switchTo().defaultContent();
				
				// frame 5
				
				WebElement frame5 = driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
				driver.switchTo().frame(frame5);
				//driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Hello");
				
				//clicking on the link available in frame 5
				
				WebElement link = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='https://a9t9.com']")));
				
				link.click();
				driver.switchTo().frame(0);
				WebElement logo=driver.findElement(By.xpath("//a[@id='logo']"));
				System.out.println("Logo display status : "+logo.isDisplayed());
		

	}

}
