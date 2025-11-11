package day29;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdownDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drp_country= driver.findElement(By.xpath("//select[@id='country']"));
		Select country = new Select(drp_country);
		
		//select option from the drop down
		country.selectByVisibleText("France");
		country.selectByValue("india");
		country.selectByIndex(0);
		
		//capture the options from the dropdown
		List<WebElement> option=country.getOptions();
		
		//Check how many countries are listed in that Dropdown
		System.out.println(option.size());
		
		for(WebElement op :option)
		{
			System.out.println(op.getText());
		}

	}

}
