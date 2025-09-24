package UsingSelectClass;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class HandlingSingleSelectDD {
       public static void main(String[] args) throws InterruptedException {
		//launch the browser
    	   WebDriver driver=new ChromeDriver();
    	//  maximize the browser
    	   driver.manage().window().maximize();
    	//  implicit wait
    	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	//navigate to application
    	   driver.get("https://www.amazon.in/");
    	//identify drop down
    	 WebElement dd = driver.findElement(By.id("searchDropdownBox"));
    	//Create an obj of select class
    	 Select s=new Select(dd);
    	//Select the option with index
    	 s.selectByIndex(8);
    	 Thread.sleep(3000);
    	//select option by value
    	 s.selectByValue("search-alias=stripbooks");
    	 Thread.sleep(3000);
    	// select option by visible text
    	 s.selectByVisibleText("Electronics");
    	 Thread.sleep(3000);
    	//fetch all options
    	List<WebElement> options = s.getOptions();
    	for(WebElement ele:options){
    		System.out.println(ele.getText());
    		
	}
    	//fetch all selected options`
    	List<WebElement> options1 = s.getAllSelectedOptions();
    	for (WebElement e : options1) {
			System.out.println(e.getText());
		}
    	//fetch the first selected option
    	System.out.println(s.getFirstSelectedOption().getText());
    	//check whether the dd is multiselect dd
    	System.out.println(s.isMultiple());
  
    	//close the browser
    	driver.quit(); 
	}
}
