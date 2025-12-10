package Day5;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class SecondFile {
	
	
	@BeforeSuite
	public void dbconnection() {
		
		System.out.println("code for db connection");
	}
	
	   @AfterSuite
      public void dbconnectionclose() {
		
		System.out.println("code for db connection");
	}
	
	
	@Test (groups = "system")
	public void VehicleDetails() {
		
		System.out.println("blah balh");
		
	}
	@Test  (groups = "regression")
    public void Vehicleinfo() {
    	
    	System.out.println("Code for vehicle info");
		
	}
	
	

}
