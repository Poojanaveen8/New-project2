package Day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestMoreFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", ".\\Resources\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html");
		
		// to find the the frame by webelement, right click and inspect. Close all the tabs and slowly open the frames from frameset and select one highlighted 
  
		
	WebElement fram = driver.findElement(By.xpath("/html/frameset/frame"));
	driver.switchTo().frame(fram);  // frinding the frame by WebElement 
	
	driver.findElement(By.linkText("com.thoughtworks.selenium.webdriven.commands")).click();
	
	//driver.findElement(By.xpath("/html/body/div[3]/table/tbody[2]/tr[4]/td[1]/a")).click();
	
	 // 3 switch to --1.Window 2. alerts 3. Frames
	   
	
	
	}

}
