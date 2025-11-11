package day34;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		// Minimum slider element
		WebElement min_slider= driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
		System.out.println("Location of min_slider : "+min_slider.getLocation());
		
		act.dragAndDropBy(min_slider, 100, 249).perform();
		System.out.println("New Location of Minimum Slider : "+min_slider.getLocation());
		
		// Maximum slider element
		WebElement max_slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
		System.out.println("Location of Max Slider :"+max_slider.getLocation());
		act.dragAndDropBy(max_slider, -100, 249).perform();
		System.out.println("New Location of max slider : "+max_slider.getLocation());

	}

}
