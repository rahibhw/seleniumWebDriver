package day41;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*1) Login   -- @BeforeMethod
2) Search -- @Test
3)Logout --  @AfterMethod
4)Login
5)Advanced search  --- @Test
6)Logout
*/

public class AnnotationDemo {
	
	    @BeforeMethod
         void login()
         {
	        System.out.println("This is login method... before method");
         }
	    @AfterMethod
	    void logout()
	    {
	    	System.out.println("This is logout...after method");
	    }
	    
	    @Test(priority=1)
	    void search()
	    {
	    	System.out.println("This is search Method..Test1");
	    }
	    
	    @Test(priority=2)
	    void advanceSearch()
	    {
	    	System.out.println("This is Advance search Method..Test2");
	    }
}
