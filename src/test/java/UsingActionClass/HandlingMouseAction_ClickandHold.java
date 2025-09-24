package UsingActionClass;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseAction_ClickandHold {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
	    WebDriver driver= new ChromeDriver();
	   //maximize the browser 
	    driver.manage().window().maximize();
	   //implicit wait 
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   //navigate to application 
	    driver.get("https://demoapps.qspiders.com/ui/clickHold");
	   //identify right click element 
	    WebElement hold = driver.findElement(By.id("circle"));
	    Actions act=new Actions(driver);
	    act.clickAndHold(hold).perform();
	   Thread.sleep(3000);
	   act.release(hold).perform();
	   Thread.sleep(2000);
	   
	  //close the browser 
	    driver.quit();
	    

	}

}
