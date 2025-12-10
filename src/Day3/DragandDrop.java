package Day3;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", ".\\Resources\\Drivers\\chromedriver.exe");
		

		WebDriver driver = new ChromeDriver();
		// below is the line of code to find the path of chrome exe when moved to resources / new folder 
		
		driver.get("http://cookbook.seleniumacademy.com/DragDropDemo.html");
		
		// always use the below line of code to maximize the window and reduce waiting period 
		
		driver.manage().window().maximize();
		
		// use implicit wait - it will wait for all the components to load. it will increase productivity
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 
		
		
		WebElement drag = driver.findElement(By.xpath("//*[@id='draggable']/p"));
		WebElement drop = driver.findElement(By.xpath("//*[@id='droppable']/p"));
		
		Actions objs = new Actions(driver); 
		objs.dragAndDrop(drag, drop).perform();
		
	}

}
