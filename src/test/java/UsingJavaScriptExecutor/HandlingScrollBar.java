package UsingJavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollBar {
       public static void main(String[] args) throws InterruptedException {
		//launch the browser
    	   WebDriver driver=new ChromeDriver();
    	//maximize the browser
    	   driver.manage().window().maximize();
    	//implicit wait
    	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	//navigate to application
    	   driver.get("https://www.amazon.in/");
    	   Thread.sleep(3000);
    	//scroll the webpage using hardcoded coordinates
    	  //step1 :downcast JSE with webdriver ref variable
    	   JavascriptExecutor js=(JavascriptExecutor)driver;
    	 //step2 :execute java script code
    	   js.executeScript("window.scrollBy(0,700)");
    	   Thread.sleep(2000);
    	 //Scroll the webpage using element coordinate
    	      WebElement amazon = driver.findElement(By.xpath("//a[@aria-label=\"Amazon India Home\"]"));
    	     int x = amazon.getLocation().getX();
    	     int y = amazon.getLocation().getY();
    	   //  js.executeScript("window.scrollBy("+x+","+y+")");
    	     
    	     //scroll the web page using element ref variable 
    	       // js.executeScript("arguments[0].scrollIntoView(true)", amazon);
    	     //scroll till bottom of the webpage
    	      js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
    	     Thread.sleep(1000);
    	     js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
    	     Thread.sleep(1000);
    	//close the browser
    	   driver.quit();
	}
}
