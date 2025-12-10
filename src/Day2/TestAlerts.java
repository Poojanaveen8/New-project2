package Day2;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/Alerts.html");
		
		// **ALert popup boxes are not webpages
		
		// Webdriver, Webelement, and Alert are the interfaces
		// Select is the class
		
		//driver.findElement(By.id("simple")).click();
	     // switch to not windows but to alerts 
		
	/*  Alert alrt = driver.switchTo().alert();
	  alrt.accept();
	  // since it was too quick we use below code
	  Thread.sleep(3000);  //3000 milisecs = 3 secs
	  alrt.accept();*/
	  
	/*  driver.findElement(By.id("confirm")).click();
	  Alert alrt1 = driver.switchTo().alert();
	  Thread.sleep(3000);
	  alrt1.accept();  */
		
	/*	driver.findElement(By.id("confirm")).click();
		Alert alrt1 = driver.switchTo().alert();
		  Thread.sleep(3000);
		  alrt1.dismiss(); */
		
		driver.findElement(By.id("prompt")).click();
	 Alert alrt2 = driver.switchTo().alert();
	  Thread.sleep(2000);
	  alrt2.sendKeys("naveen");
	  alrt2.accept();
		
		
}

}
