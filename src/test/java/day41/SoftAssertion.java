package day41;

import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	
	@Test(priority=1)
	void checkHardAssertion()
	{
		//SoftAssertion sa = new SoftAssertion();
		
		
		
		System.out.println("Print 1");
		System.out.println("Print 2");
		
		Assert.assertTrue(false);
		
		System.out.println("Print 4");
		System.out.println("Print 5");
	}
	
	@Test(priority=2)
	void checkSoftAssertion()
	{
		//SoftAssertion sa = new SoftAssertion();
		
		SoftAssert sa = new SoftAssert();
		
		System.out.println("Print 1");
		System.out.println("Print 2");
		
		sa.assertTrue(false);
		
		System.out.println("Print 4");
		System.out.println("Print 5");
		
		sa.assertAll();
	}

}
