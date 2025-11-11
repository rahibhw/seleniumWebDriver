package day42;

import org.testng.annotations.Test;

public class TestPayment {
	
	@Test(priority=1, groups = {"sanity","regression","functional"})
	void inrPayments()
	{
		System.out.println("Payment via INR");
	}
	
	@Test(priority=2, groups = {"sanity","regression","functional"})
	void dollarPayments()
	{
		System.out.println("Payment via $");
	}

}
