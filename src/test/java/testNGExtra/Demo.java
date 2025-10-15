package testNGExtra;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {
	@Test
	public void case1() {
		//System.out.println("This is case1");
		Reporter.log("Hey there !!! Please go elsewhere....", false);
	}
	@Test
	public void case2() {
		//System.out.println("This is case2");
		Reporter.log("Hey there !!!....", true);
	}
	@Test
	public void case3() {
		System.out.println("This is case3");
	}

}
