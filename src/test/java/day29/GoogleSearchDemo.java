package day29;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GoogleSearchDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://www.google.com");
		driver.manage().window().maximize();

		WebElement searchBox = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));

		searchBox.sendKeys("selenium");
		
		Thread.sleep(5000);
		
		//List<WebElement> options=wait.until(ExpectedConditions.visibilityOfAllElements( By.xpath("//div[@class='erkvQe']//ul[@jsname='bw4e9b']/li")));
		//wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='erkvQe']//ul[@jsname='bw4e9b']/li")));

		//List<WebElement> options = driver.findElements(By.xpath("//div[@class='erkvQe']//ul[@jsname='bw4e9b']/li"));
        List<WebElement> options = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		System.out.println(options.size());
		
		for (WebElement op : options)
		{
			if(op.getText().equals("selenium"))
			{
				op.click();
				break;
			}
		}

		

	}
}


