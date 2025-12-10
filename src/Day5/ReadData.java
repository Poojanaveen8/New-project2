package Day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadData {
	
	// to automate by providing data from excel sheet
	
	@Test(dataProvider ="datasource")   // to provide link to the dataprovider we have to include @test(dataprovide= " name" )
	public void Calculator(String height, String weight) {  // here in the (), we use height and weight to send directly in send keys
		
		System.setProperty("webdriver.chrome.driver", ".\\Resources\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://cookbook.seleniumacademy.com/bmicalculator.html");
		driver.findElement(By.id("heightCMS")).sendKeys(height);  // in the sendkeys we can give the nos directly. but to run many data send parameters 
		driver.findElement(By.id("weightKg")).sendKeys(weight);
		driver.findElement(By.id("Calculate")).click();
	}
	
	@DataProvider(name= "datasource")  // this annotation will get the data from excel sheet and provide data to test cases
	
	// data provider reurn double type of array 
	public Object[][] generatedata() {
		
		// String[][] data = {{"150","68"},{"155","88"}};   // 50 is the height and 150 is the weight 
		return data;
		
		
		

		
	}

}
