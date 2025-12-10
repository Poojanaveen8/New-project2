package Day5;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MoreTestNG {

	
	//BeforeMethod --execute before every test cases 
	@BeforeTest
	public void setupDriver() {
		
		System.out.println("Code for setting up desired driver");
	}
	
	
	@Test(priority=1,groups = "system")
	public void register() {
		
		System.out.println("Registration code goes here");
	}
	
	@Test(priority=2, groups = "sanity")
	public void login() {
		
		System.out.println("Login code goes here");
	}
	
	@Test(priority=3, groups = "system")
	public void driverdetails() {
		
		System.out.println("Driver details here");
	}
	
	//@AfterMethod -- after every test cases 
	@AfterTest
public void closeDriver() {
		
		System.out.println("Code for closing up desired driver");
	}
	
	

}
