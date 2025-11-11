package day41;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*1) Login --- @BeforeClass
2) Search --- @Test
3) Adv search   --- @Test
4) Logout  -- -AfterClass
*/
public class AnnotationDemo2 {

    @BeforeClass
    void login()
    {
       System.out.println("This is login method... before method");
    }
   @AfterClass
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
