package day41;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAseertionDemo {
	
	@Test
	
	void testAssertionConcept()
	{
		// Assert.assertTrue(false);
		// Assert.assertEquals("xyz", "abc"); // java.lang.AssertionError: expected
		// [abc] but found [xyz]

		// Assert.assertFalse(true); // java.lang.AssertionError: expected [false] but
		// found [true]
		// Assert.assertFalse(1==1);
		// Assert.assertTrue(true); //pass
		// Assert.assertTrue(false); //failed

		// Assert.assertTrue(1==2); //fail
		// Assert.assertTrue(1==1); //passed
		
		Assert.fail();
	}

}
