package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Test
public class AssertTest2 {
	
	
	// executing multiple Assert class in same test case ..
	public void validatecheckboxstate() {
		
		System.setProperty("webdriver.chrome.driver", ".\\Resources\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/Config.html");
	boolean stateoflamp = 	driver.findElement(By.xpath("//*[@id=\'tabs-1\']/p[3]/input[4]")).isEnabled();
	//System.out.println("The current enabled status of lamp is" + stateoflamp);
	
	SoftAssert sfrt = new SoftAssert(); // soft ASSERT IS TO RUN THE CASES EVEN WHEN IT IS FAILED 
	// WE HAVE A CREATE AN OBJECT OF SOFT ASSERT AND CALL THAT OBJ. 
	
    sfrt.assertEquals(stateoflamp, true, "hey looks like the msg did not fast"); // INSTEAD OF ASSERT.ASSETEQUAL WE USE OBJ....
     
     String ACTUALREADING = driver.findElement(By.xpath("//*[@id=\'tabs-1\']/h2")).getText();
 	sfrt.assertEquals(ACTUALREADING, "Hello car");  
 	sfrt.assertAll();
	}

	
	

}
