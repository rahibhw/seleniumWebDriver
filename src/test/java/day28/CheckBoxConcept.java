package day28;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxConcept {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//select specific one checkbox
		//driver.findElement(By.xpath("//input[@id='tuesday']")).click();
		
		//Total number of checkBoxes available 
		List<WebElement> chkbox =driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println("Total checkBoxes are : "+chkbox.size());
		
		// Select all the checkBoxes using for..each loop
		
		/*for(WebElement cb: chkbox)
		{
			cb.click();
		}
		*/
		// Select all the checkBox using classing for loop
		/*for (int i=0; i<chkbox.size();i++)
		{
			chkbox.get(i).click();
		}*/
		//Select last 3 checkboxes
				// total Number of checkboxes-how many checkboxes to be selected= startign index
				//7-3= 4 ( startign index)
		for(int i=4;i<chkbox.size();i++)
		{
			chkbox.get(i).click();
		}
		// Now we need to uncheck all the 3 checkboxes from previous code and check only first 2 checkboxes
		for(int j=0; j<chkbox.size();j++)
		{
			if(chkbox.get(j).isSelected())
			{
			   chkbox.get(j).click();
			}
			else if (j==0 || j==1)
			{
				chkbox.get(j).click();
			}
				
		}
		System.out.println(chkbox.get(0).isSelected());

	}

}
