package Day4;

import org.testng.Assert;  // org.testng is the package, Assert is the class 
import org.testng.annotations.Test;

public class TestFrameWork {

	@Test(priority=1) // adding test NG jars --TESTng ANNOTATION

	public void register() {
		// the intention is to convert java files to test cases

		System.out.println("here the registration code is done");
		Assert.fail(); // assert class will forcefully fail the test case
		// 

	}
	
	@Test(priority=2, dependsOnMethods = "register")  // priority is to control the sequence of execution
	public void login(){
		
		System.out.println("here the login will run");
		
		
		
		}
	
	
	

	
}
