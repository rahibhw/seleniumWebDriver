package day41;

import org.testng.annotations.*;

public class AllAnnotationsDemo {
	@BeforeSuite
	void bs()
	{
		System.out.println("This is before suite...");
	}
	@AfterSuite
	void as()
	{
		System.out.println("This is after suite...");
	}
	@BeforeTest
	void bt()
	{
		System.out.println("This is before Test..");
	}
	@AfterTest
	void at()
	{
		System.out.println("This is after test..");
	}
	@BeforeClass
	void bc()
	{
		System.out.println("This is before class...");
	}
	@AfterClass
	void ac()
	{
		System.out.println("This is after class...");
	}
	@BeforeMethod
	void bm()
	{
		System.out.println("This is before method...");
	}
	@AfterMethod
	void am()
	{
		System.out.println("This is after method...");
	}
	@Test(priority=2)
	void test1()
	{
		System.out.println("This is real test 1..");
	}
    @Test(priority=1)
	void test2()
	{
		System.out.println("This is real test 2..");
	}

}
