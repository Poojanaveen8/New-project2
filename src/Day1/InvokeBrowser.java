package Day1;

import org.openqa.selenium.By;  // ITS SHOWS C WHEN U HOVEROVER IT. SO ITS A CLASS 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvokeBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// need slenium jar and chrome exe 
		
	// webdriver is an interface which help to interact all the web pages of the browser
	// this interface help to find something 
		System.setProperty("webdriver.chrome.driver", ".\\Resources\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://newtours.demoaut.com/mercuryregister.php");  // get is always to invoke a browser
		// driver.get("https://www.walmart.ca/en");
    	
		String title= 	driver.getTitle();  // to read the title of WebPage
	    System.out.println(title);
	    
	    // find particular element from HTML tag 
	    // there are 8 different ways to locate an Web Element 
	    
	    
	    driver.findElement(By.name("firstName")).sendKeys("WOOP WOOP");
	    driver.findElement(By.name("lastName")).sendKeys("blah blah");
	 //   driver.findElement(By.name("register")).click();
	   // driver.findElement(By.xpath("/html/body/div/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[18]/td/input")).sendKeys("");
	    driver.findElement(By.xpath("/html/body/div/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[9]/td[2]/input")).sendKeys("Scarborough");
	   // driver .findElement(By.cssSelector("body > div > table > tbody > tr > td:nth-child(2) > table > tbody > tr:nth-child(4) > td > table > tbody > tr > td:nth-child(2) > table > tbody > tr:nth-child(5) > td > form > table > tbody > tr:nth-child(2) > td:nth-child(2) > input"))
	 //  driver.findElement(By.id("userName"))
	    driver.findElement(By.linkText("SUPPORT")).click();  // always with HYPERLINK
	    driver.findElement(By.partialLinkText("SUPP")).click();  // SAME AS LINK TEXT BUT PARTIAL (REDUCED CHARCATERS)
	    
	    // "SELECT" IS THE CLASS WHICH HELP TO WORK ON DROPDOWNS
	    // Select class and 3 methods is all we need to work on Dropdowns 
	    
	    
	   
	    
	        
	    
	    
	    
	    
	    
	
		

	}

}
