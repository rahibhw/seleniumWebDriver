package day42;

import org.testng.annotations.Test;

public class TestLogin {
	
	@Test(priority=1 , groups="regression")
	void gmailLogin()
	{
		System.out.println("Test with gmail login..");
	}
	
	@Test(priority=2, groups={"regression"})
	void mobileLogin()
	{
		System.out.println("Test with mobile login..");
	}
	
	@Test(priority=3, groups={"regression"})
	void facebookLogin()
	{
		System.out.println("Test with facebook login..");
	}

}
