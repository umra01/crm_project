package testNGExtra;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Working_with_Assertion {
	@Test
	public void demoOfHardAssert() {
		boolean status1=true;
		boolean status2=false;
		
		String a="abc";
		String b="pqr";
		String c="abc";
		String d="rst";
		
		Object obj1=null;
		Object obj2=new Object();
		
		Assert.assertTrue(status1);
		Assert.assertFalse(status2);
		
		Assert.assertEquals(a, c);
		Assert.assertNotEquals(c, d);
		
		Assert.assertNull(obj1);
		Assert.assertNotNull(obj2);
		 
		SoftAssert sa=new SoftAssert();
		Assert.assertTrue(status2);
		
	}

}
