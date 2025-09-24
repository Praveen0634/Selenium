package UsingSelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingMultiSelectDD {
     public static void main(String[] args) throws InterruptedException {
		//launch the browse
    	 WebDriver driver=new ChromeDriver();
    	//maximize the browser
    	 driver.manage().window().maximize();
    	//implicit wait 
    	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	//navigate to application
    	 driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
    	// identify element
    	 driver.findElement(By.linkText("Multi Select")).click();
    
    	 WebElement d = driver.findElement(By.id("select-multiple-native"));
    	//create an obj for select class
    	 Select s=new Select(d);
    		// check whether dd is multiple select 
    	 System.out.println(s.isMultiple());
    
    	//selecting  the option with indexing
    	 s.selectByIndex(2);
    	 Thread.sleep(3000);
    	// selecting the option with value 
    	 s.selectByValue("Mens Casual Slim Fit");
    	 Thread.sleep(3000);
    	//selecting the option with visible text
    	 s.selectByVisibleText("WD 4TB Gaming Drive ...");
    	 Thread.sleep(3000);
    	//fetch the all options
    	 List<WebElement> options = s.getOptions();
    	 System.out.println("<<<<<<<<all options>>>>>>>>");
    	 for (WebElement e : options) {
    		 System.out.println(e.getText());
		}
    	// fetch all selected options
    	 List<WebElement> options1 = s.getAllSelectedOptions();
    	 System.out.println("<<<<<<all selected options>>>>>>");
    	 for (WebElement el : options1) {
			System.out.println(el.getText());
		}
    	// fetch  first selected option
    	 System.out.println("<<<<<<<<first select>>>>>>>>");
    	 System.out.println(s.getFirstSelectedOption().getText());
//    	// deselecting option by indexing
//    	 s.deselectByIndex(2);
//    	 Thread.sleep(3000);
//    	//deselecting option by value
//    	 s.deselectByValue("Mens Casual Slim Fit");
//    	 Thread.sleep(3000);
//    	//deselecting option by visible text
//    	 s.deselectByVisibleText("WD 4TB Gaming Drive ...");
//    	 Thread.sleep(3000);
//    	//deselecting options by all
    	 s.deselectAll();
    	 //identify add button
    	 s.selectByIndex(2);
    	 s.selectByValue("Mens Casual Slim Fit");
    	 s.selectByVisibleText("WD 4TB Gaming Drive ...");
     	  driver.findElement(By.xpath("//button[@class=\"bg-orange-500 p-2 text-white rounded w-[150px]\"]")).click();
     	  Thread.sleep(3000);
     	
    	// close the browser
    	 driver.quit();
	}
}
