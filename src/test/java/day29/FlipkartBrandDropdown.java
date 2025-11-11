package day29;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartBrandDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/search?sid=c54&otracker=CLP_Filters");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[@class='e+xvXX KvHRYS']")).click();
		Thread.sleep(5000);
		//Selecting one value from the Brand
		//driver.findElement(By.xpath("//div[@class='lx8H6m']/div [@title='Voltas']//div[@class='XqNaEv']")).click();
		//driver.findElement(By.xpath("//div[@title='Voltas']//div[@class='XqNaEv']")).click();
		
		List<WebElement> option = driver.findElements(By.xpath("//div[@class='QCKZip hpLdC3']"));
		System.out.println(option.size());
		
		for(WebElement op:option)
		{
			if(op.getText().equals("LG"))
			{
				driver.findElement(By.xpath("//div[@class='XqNaEv']")).click();
			}
		}
		
		

	}

}
