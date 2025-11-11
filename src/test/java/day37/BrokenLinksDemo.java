package day37;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

// capture all links and check whether all the links has target URL or not
// then we will check the status code of the link after hitting or connecting them to server 
// status >=400 - means the link is broken
/*
1) Link    href="https://xyz.com"

2) https://xyz.com ---> server ---> status code

3)  status code>=400   broken link
 status code <400   not a broken link

 */
public class BrokenLinksDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();

		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println(allLinks.size());

		int brokencount = 0;

		for (WebElement link : allLinks) {
			String url = link.getAttribute("href"); // getting href value and storing into url String

			if (url.equals(null) || url.isEmpty()) {
				System.out.println("href value is empty or null so not possible to check");
				continue;
			}
			//hit url to the server
			try {
				URL targetUrl = new URL(url); // converted href value from string to URL format
				HttpURLConnection conn = (HttpURLConnection) targetUrl.openConnection(); // open connection to the server
				conn.connect(); //connect to server and sent request  the server

				if (conn.getResponseCode() >= 400) {
					System.out.println(url+"====> a broken link");
					brokencount++;
				} else {
					System.out.println(url+"====> Not a broken link");
				}
			} catch (Exception e) {
				System.out.println("Exception handled properly");
			}
		}

		System.out.println("Total broken links in the page are :" + brokencount);
	}

}
