package day41.subPackage1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {

	@Test
	void display()
	{
		System.out.println("Real test from display method from C1");
	}
	
	@BeforeTest
	void bc()
	{
		System.out.println("This is before Test");
	}
	@AfterTest
	void ac()
	{
		System.out.println("This is after Test");
	}
}
