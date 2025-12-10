package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Z1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		//	driver.get("http://cookbook.seleniumacademy.com/");
	        driver.get("http://cookbook.seleniumacademy.com/Config.html");
	        
	        driver.findElement(By.xpath("//*[@id='tabs-1']/p[2]/input[2]")).click();
	        driver.findElement(By.xpath("//*[@id='tabs-1']/p[3]/input[2]")).click();
	        
	   String txt  =   driver.findElement(By.xpath("//*[@id='tabs-1']/h2")).getText();
	   System.out.println(txt);

	}

}
