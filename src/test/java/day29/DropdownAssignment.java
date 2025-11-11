package day29;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropdownAssignment {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//select[@id='country-list']")).click();
		
		List<WebElement> options = driver.findElements(By.xpath("//select[@id='country-list']/option"));
		System.out.println("Total countries in the dropdown : "+options.size());
		
		for(WebElement op:options)
		{
			if(op.getText().equals("France"))
			{
				op.click();
				break;
			}
		}
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='state-list']//option[text()='Select State']")));
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//select[@id='state-list']//option")));
		WebElement stateList = driver.findElement(By.xpath("//select[@id='state-list']"));
		stateList.click();
		
		List<WebElement> stateoption = driver.findElements(By.xpath("//select[@id='state-list']//option"));
		System.out.println("total states in the dropdown : "+stateoption.size());
		
		for (WebElement ops:stateoption)
		{
			if(ops.getText().equals("Ile-de-France"))
			{
				ops.click();
				break;
			}
		}

	}

}
