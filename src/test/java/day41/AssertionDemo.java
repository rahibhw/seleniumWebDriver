package day41;

import org.testng.Assert;
import org.testng.annotations.*;

public class AssertionDemo {
	
	@Test
	void testTitle()
	{
		String exp_title = "opencart";
		String act_title = "opencart";
		/*
		if(act_title.equals(exp_title))
		{
			System.out.println("My test is passed");
		}
		else
		{
			System.out.println("My test is failed");
		}
		*/
	    //Assert.assertNotEquals(act_title,exp_title);
		//Assert.assertEquals(act_title, exp_title);
		if(exp_title.equals(act_title))
		{
			System.out.println("test passed");
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("test failed");
			Assert.assertTrue(false);
		}
	}

}
