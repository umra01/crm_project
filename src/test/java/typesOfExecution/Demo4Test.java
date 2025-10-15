package typesOfExecution;

import org.testng.annotations.Test;

public class Demo4Test {
	
	@Test(groups="smoke")
	public void case4() {
		System.out.println("This is smoke ");
	}
	
	@Test(groups="reg")
	public void case5() {
		System.out.println("This is regression");
	}
	
	@Test(groups={"smoke","reg"})
	public void case6() {
		System.out.println("This is smoke ");
		System.out.println("This is regression");
			
		}
	}


