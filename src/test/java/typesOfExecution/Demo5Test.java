package typesOfExecution;

import org.testng.annotations.Test;

public class Demo5Test {
	
	@Test(groups="smoke")
	public void case7() {
		System.out.println("This is smoke ");
	}
	
	@Test(groups="reg")
	public void case8() {
		System.out.println("This is regression ");
	}
	
	@Test(groups="")
	public void case9() {
		System.out.println("This is none ");
	}

}
