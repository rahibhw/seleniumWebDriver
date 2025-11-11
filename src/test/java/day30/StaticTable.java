package day30;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Calculate number of rows
		// This is for the case when we need a unique table in the webPage 
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
	// When we sure the web page just have one table throughout the page
		//int rows = driver.findElements(By.tagName("tr")).size();
		System.out.println("Total rows in BookTable are : "+rows);
		
		// Calculate number of columns
		int cols =driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		//int cols=driver.findElements(By.tagName("th")).size();  //single table

		System.out.println("Total columns in the table are : "+cols);
		
		//3) Read data from specific row and column (ex: 5th row and 1st colum)
		
		/*String speData = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println("Value of Row 5 and col 1 is : "+speData);*/
		
		//4) read data from all the rows and colums
		/*System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
		for (int r=2;r<=rows;r++)
		{
			for(int c=1; c<=cols;c++)
			{
				String data =driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(data+"\t");
				
			}
			System.out.println();
		}
		*/
		
		//5) Print book names whose author is Mukesh
		

		/*for(int r =2; r<=rows;r++)
		{
			String authorName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			if(authorName.equals("Mukesh"))
			{
				String bookName =driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println(bookName+"     "+authorName);
			}
			
		}
		*/
		//6) Find total price of all the books
		
		int totalPrice = 0;
		
		for(int r =2; r<=rows; r++)
		{
			String price = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			totalPrice = totalPrice+Integer.parseInt(price);
		}
		System.out.println(totalPrice);
		
		
	}
}


