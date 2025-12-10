package Day3;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NowNew {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/Config.html");
		driver.findElement(By.id("chatbutton")).click();
		// for a window there is one way to find the name
	Set<String> windowset = driver.getWindowHandles(); // windowhandles gives u all ids
	Iterator<String> itrt = windowset.iterator();  // import jave.util // iterator gives u change to move from diff ids 
	String parentid = itrt.next();  // next is to jump  inside the launfry basket of ids  
	String Childid = itrt.next();
	driver.switchTo().window(Childid);
	
	String txt =	driver.findElement(By.xpath("/html/body/div/h3")).getText();
	System.out.println(txt);

	}

}
