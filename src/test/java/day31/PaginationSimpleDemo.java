package day31;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationSimpleDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		int totalPages = driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();

		// repeating pages
		for (int p = 1; p <= totalPages; p++) {
			int rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
			// String [] nameArray = new String [rows];
			if (p > 1) {
				WebElement activePage = driver.findElement(By.xpath("//ul[@id='pagination']//li[" + p + "]"));
				activePage.click();
				Thread.sleep(5000);
			}

			/*
			 * for(int r = 1; r<= rows ; r++) {
			 * 
			 * WebElement name =
			 * driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+
			 * "]//td[2]")); String text = name.getText(); nameArray[r-1]= text; }
			 */
			for (int r = 1; r <= rows; r++) {
				String nm = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]//td[2]"))
						.getText();

				if (nm.equals("VR Headset")) {

					WebElement productPrice = driver
							.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]//td[3]"));
					System.out.println("Price of the target product is : " + productPrice.getText());
					WebElement product = driver
							.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]//td[4]/input"));
					product.click();
					break;
					
				}
			}

		}

	}
}
