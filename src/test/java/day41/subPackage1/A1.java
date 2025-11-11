package day41.subPackage1;

import org.testng.annotations.*;
public class A1 {
	
	@Test
	void login()
	{
		System.out.println("Real test from Login method");
	}
	
	@BeforeSuite
	void bs()
	{
		System.out.println("This is before suite");
	}

}
