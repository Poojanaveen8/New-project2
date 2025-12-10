package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TryMoreSwitches {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 3 switches basically. switch to window, alerts, frames
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html");
		// because the webpage has 3 parts. for ex 1.packages 2. class 3.overview . since the overview is index 2 
		
		driver.switchTo().frame(2); // finding the frame by id
		driver.findElement(By.xpath("/html/body/div[3]/table/tbody[2]/tr[6]/td[1]/a")).click();
		
		// overloading : frame method has 3 types. int , string and webElement 
		// there are different types to find frames 

	}

}
