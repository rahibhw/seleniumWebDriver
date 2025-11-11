package day41.subPackage1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class B1 {

	@Test
	void logout()
	{
		System.out.println("Real test from logout method B1");
	}
	
	@AfterSuite
	void bs()
	{
		System.out.println("This is After suite");
	}
	@BeforeClass
	void bc()
	{
		System.out.println("This is before class of B1");
	}
	@AfterClass
	void ac()
	{
		System.out.println("This is after class of B1");
	}
}
