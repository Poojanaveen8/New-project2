package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MoreWebElements2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// get, get title methods
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/Config.html");
		/*driver.findElement(By.xpath("//*[@id='helpbutton']")).click();
		driver.switchTo().window("HelpWindow"); // to switch from parent window to child window
		String txt = driver.findElement(By.xpath("/html/body/div/p")).getText();  // here x path is absolute x path
		System.out.println(txt);*/
		
  	/*	driver.findElement(By.id("visitbutton")).click();
		driver.switchTo().window("VisitUsWindow");
		String txt = driver.findElement(By.xpath("/html/body/div/h3")).getText();
		System.out.println(txt); */
		
		// for chatbutton we need to do extra as there is no child name // not ended 
		
		driver.findElement(By.id("chatbutton")).click();  
		driver.switchTo().window("");
		String txt = driver.findElement(By.xpath("/html/body/div/p")).getText();
		System.out.println(txt);
		
		
		
		

	}

}
