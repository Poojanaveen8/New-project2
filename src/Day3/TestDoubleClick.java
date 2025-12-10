package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestDoubleClick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/DoubleClickDemo.html");
	WebElement ddclick = 	driver.findElement(By.id("message"));
	//ddclick is the webelment
	
	// actions is the class to do this 
	
	Actions obja = new Actions(driver); // driver is the reference variable of WebDriver thats is the reason 
	obja.doubleClick(ddclick).perform();
	
	
		

	}

}
