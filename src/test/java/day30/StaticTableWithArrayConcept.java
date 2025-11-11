package day30;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTableWithArrayConcept {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.findElement(By.xpath("//select[@name='fromPort']")).sendKeys("Boston");
		driver.findElement(By.xpath("//select[@name='toPort']")).sendKeys("London");
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		
		int rows =driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();
		System.out.println("Number of rows : "+rows);
		
		//6 - capture prices then store in array
		String []priceArray = new String[rows];
		
		for(int r =1; r<=rows; r++)
		{
			String price = driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
			
			priceArray[r-1]=price;
		}
		
		System.out.println("price array is "+Arrays.toString(priceArray));
		//7- Sort prices then find lower price value
		Arrays.sort(priceArray);
		String lowestPrice = priceArray[0];
		System.out.println("Lower price:"+lowestPrice);
		
		//8- Find record in table having lower price
		for (int r=1; r<=rows;r++)
		{
			String pr = driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[6]")).getText();
			if(pr.equals(lowestPrice))
			{
				driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]//td[1]//input")).click();
				break;
			}
		}
		
		//9 - Fill the details then click on Purchase Flight button
		driver.findElement(By.id("inputName")).sendKeys("John");
		driver.findElement(By.id("address")).sendKeys("1403 American Beauty Ln");
		driver.findElement(By.id("city")).sendKeys("Columbus");
		driver.findElement(By.id("state")).sendKeys("OH");
		driver.findElement(By.id("zipCode")).sendKeys("43240");
		driver.findElement(By.id("creditCardNumber")).sendKeys("6789067345231267");
		driver.findElement(By.id("creditCardYear")).clear();
		driver.findElement(By.id("creditCardYear")).sendKeys("2023");
		driver.findElement(By.id("nameOnCard")).sendKeys("John Canedy");
		driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();

		
		WebElement thnkNote =driver.findElement(By.xpath("//h1[normalize-space()='Thank you for your purchase today!']"));
		
		if(thnkNote.isDisplayed())
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("test Failed");
		}
		
	}

}
