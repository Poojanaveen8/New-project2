package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class AssertTest {
	
	public void validatecheckboxstate() {
		
		System.setProperty("webdriver.chrome.driver", ".\\Resources\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/Config.html");
	boolean stateoflamp = 	driver.findElement(By.xpath("//*[@id=\'tabs-1\']/p[3]/input[4]")).isEnabled();
	//System.out.println("The current enabled status of lamp is" + stateoflamp);
	
     Assert.assertEquals(stateoflamp, true, "hey looks like the msg did not fast");   // making to fail the test case
	}
@Test	
public void validateheading() { 
	System.setProperty("webdriver.chrome.driver", ".\\Resources\\Drivers\\chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	driver.get("http://cookbook.seleniumacademy.com/Config.html");
   /*boolean stateoflamp = 	driver.findElement(By.xpath("//*[@id=\'tabs-1\']/p[3]/input[4]")).isEnabled();
//System.out.println("The current enabled status of lamp is" + stateoflamp);

 Assert.assertEquals(stateoflamp, true);   // making to fail the test case  */
	
	String ACTUALREADING = driver.findElement(By.xpath("//*[@id=\'tabs-1\']/h2")).getText();
	Assert.assertEquals(ACTUALREADING, "Hello car");   // most important to check the test cases
	
	// can check the report by opening the test-ouput and click om emailable report 
}
	
	

}
