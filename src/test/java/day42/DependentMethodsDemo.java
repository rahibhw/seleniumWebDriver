package day42;

import org.testng.Assert;
import org.testng.annotations.Test;

/*openApp
login
search - only execute when login method is passed
advancedSearch
logout*/

public class DependentMethodsDemo {
	
	@Test(priority=1)
	void openApp()
	{
		System.out.println("Launching the URL");
		Assert.assertTrue(true);
	}
	
	@Test(priority=2, dependsOnMethods= {"openApp"})
	void login()
	{
		System.out.println("Login to the application");
		Assert.assertTrue(true);
	}
	@Test(priority=3, dependsOnMethods= {"login"})
	void search()
	{
		Assert.assertTrue(false);
	}
	@Test(priority=4, dependsOnMethods= {"login","search"})
	void adSearch()
	{
		System.out.println("This is search functionality of the application");
	}
	@Test(priority=5, dependsOnMethods= {"login"})
	void logout()
	{
		System.out.println("Logging out from the application");
	}

}
