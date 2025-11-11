package day42;

import org.testng.annotations.Test;

public class TestSignUp {
	
	@Test(priority=1 , groups={"sanity"})
	void gmailSignUp()
	{
		System.out.println("Test with gmail signUp process..");
	}
	
	@Test(priority=2, groups={"sanity"})
	void mobileSignUp()
	{
		System.out.println("Test with mobile signup process..");
	}
	
	@Test(priority=3, groups={"sanity"})
	void facebookSignUp()
	{
		System.out.println("Test with facebook signUp process..");
	}

}
