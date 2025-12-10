package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Z2Dropdowns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();    // ctrl+shft+O = It will directly import the necessary classes/interfaces
		driver.get("http://newtours.demoaut.com/mercuryregister.php");
	  WebElement dropdown = driver.findElement(By.xpath("/html/body/div/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[12]/td[2]/select"));
		// findelement  is returning WebEelement
	
	   Select objs = new Select(dropdown);  // creating an object of class "Select" 
	   // constructor Select() should have a web Element(dropdown) as parameter
	   
	//   objs.selectByIndex(0);
  objs.selectByValue("26");
/*	   objs.selectByVisibleText("INDIA");
	   
	  // objs.getOptions(); // provide all the dropdown items 
	 //  objs.getOptions().get(0).getText();
	   //System.out.println( objs.getOptions().get(0).getText()); // prints ALBANIA
	   
	   objs.getOptions().get(0).getText();
	   System.out.println(objs.getOptions().get(0).getText());
	   
	   objs.getOptions().size();
	   System.out.println(objs.getOptions().size());
	   
	   for (int i=0; i<objs.getOptions().size(); i++){
		   
		   System.out.println(objs.getOptions().get(i).getText());
	   }*/
	  
		


	}

}
