package Day2;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Z3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/Alerts.html");
		driver.findElement(By.id("simple")).click();
	Alert alrt = 	driver.switchTo().alert();
//	alrt.accept();
	Thread.sleep(3000);
	alrt.accept();
	
	driver.findElement(By.id("confirm")).click();
	Alert alrt1 = driver.switchTo().alert();
	alrt1.dismiss();
	
	driver.findElement(By.id("prompt")).click();
	Alert alrt2 = driver.switchTo().alert();
	alrt2.sendKeys("naveen");
	alrt2.accept();
	
		

	}

}
