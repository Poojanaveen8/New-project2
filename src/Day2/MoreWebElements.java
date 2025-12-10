package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MoreWebElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", ".\\Resources\\Drivers\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
	//	driver.get("http://cookbook.seleniumacademy.com/");
        driver.get("http://cookbook.seleniumacademy.com/Config.html");
        driver.findElement(By.xpath("//*[@id='tabs-1']/p[2]/input[2]")).click();  // 2 xpaths- relative and absolute xpath
        
        // if the x path starts with // - it is relative x path - it is a intelligent x path. it directly reaches the destination
        // if the x path starts with / - it is absolute x path - it is always big 
        // syntax of relative x path- { // tag name [@attribute = value]
        
        // to find the x path is unique or not -click on console and write $x("//*[@id='tabs-1']/p[3]/input[1]")
        
       driver.findElement(By.xpath("//*[@id='tabs-1']/p[3]/input[1]")).click();
      String print =  driver.findElement(By.xpath("//*[@id='tabs-1']/h2")).getText();
       System.out.println(print);
	} 

}
