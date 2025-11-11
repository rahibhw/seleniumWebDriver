package day40;

import org.testng.annotations.Test;

// open application
// login to the application
//logout from the application

public class FirstTestNGTest {
	
    @Test
	void openApp()
	{
		System.out.println("Opening Application...");
	}
	@Test
	void loginApp()
	{
		System.out.println("Login is successful");
	}
	@Test
	void logoutApp()
	{
		System.out.println("This is logout from the application");
	}
}
