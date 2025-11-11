package day24;

import java.util.List;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathDetailedDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		driver.manage().window().maximize();

		// Self node - Selects the current node
		System.out.println(driver.findElement(By.xpath("//a[text()='Bharti Airtel']/self::a")).getText());

		// Parent - Selects the parent of the current node (always One)
		System.out.println(driver.findElement(By.xpath("//a[text()='Bharti Airtel']/parent::td")).getText());

		// Child - Selects all children of the current node (One or many)
		List<WebElement> li = driver.findElements(By.xpath("//a[text()='Bharti Airtel']/ancestor::tr/child::td"));
		System.out.println("No of elements are : " + li.size());

		//// Ancestor - Selects all ancestors (parent, grandparent, etc.)
		System.out.println(driver.findElement(By.xpath("//a[text()='Bharti Airtel']/ancestor::tr")).getText());

		// Descendant - Selects all descendants (children, grandchildren, etc.) of the
		// current node

		int items = driver.findElements(By.xpath("//a[text()='Bharti Airtel']/ancestor::tr/descendant::td")).size();
		System.out.println(items);

		// Following -Selects everything in the document after the closing tag of the
		// current node
		int tritems = driver.findElements(By.xpath("//a[text()='Bharti Airtel']/ancestor::tr/following::tr")).size();
		System.out.println(tritems);

		// Following-sibling : Selects all siblings after the current node

		List<WebElement> sibling = driver
				.findElements(By.xpath("//a[text()='Bharti Airtel']/ancestor::tr/following-sibling::tr"));
		System.out.println(sibling.size());

		// preceding nodes - Captures all the preceding nodes before the ancestor node
		int preItems = driver.findElements(By.xpath("//a[text()='Bharti Airtel']/ancestor::tr/preceding::tr")).size();
		System.out.println(preItems);

		// preceding-sibling - select all sibling before the current node
		List<WebElement> preceding_sibling = driver
				.findElements(By.xpath("//a[text()='Bharti Airtel']/ancestor::tr/preceding-sibling::tr"));
		System.out.println(preceding_sibling.size());

	}

}
