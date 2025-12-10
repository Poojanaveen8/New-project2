package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Z2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/Config.html");
		
	/*	driver.findElement(By.xpath("//*[@id='helpbutton']")).click();
		driver.switchTo().window("HelpWindow");
	String txt  =  	driver.findElement(By.xpath("/html/body/div/p")).getText();
	System.out.println(txt); */
		
		driver.findElement(By.xpath("//*[@id='chatbutton']")).click();
		
		driver.switchTo().window("");
	    String txt = driver.findElement(By.xpath("/html/body/div/h3")).getText();
	    System.out.println(txt);
	

	}

}
