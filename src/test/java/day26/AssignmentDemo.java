package day26;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement inputNme = driver.findElement(By.xpath("//input[@id='name']"));
		System.out.println("Name field is enabled : "+inputNme.isEnabled());
		
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("testing");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']/descendant::a"));
		
		System.out.println("Total number of links available : "+links.size());
		
		System.out.println("printing & clicking links................");
		for (WebElement e : links)
		{
			System.out.println(e.getText());
			e.click();
		}
		//After opening all the pages, capture windowid's
		Set<String> win= driver.getWindowHandles();
		System.out.println("Printing the IDs and switching to all the browsers window one by one and closing the specific browsers........"); 

		for(String wid : win)
		{
			//System.out.println(wid);
			String title = driver.switchTo().window(wid).getTitle();
			System.out.println(title);
			//if (title.equals("Testing")|| title.equals("Testing cosmetics on animals"))
			//{
				//driver.close();
			//}
		}
		
       //driver.quit(); // closing all the open browser in this session
	}

}
