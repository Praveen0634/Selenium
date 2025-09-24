package UsingActionClass;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseAction_RightClick {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
	    WebDriver driver= new ChromeDriver();
	   //maximize the browser 
	    driver.manage().window().maximize();
	   //implicit wait 
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   //navigate to application 
	    driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	   //identify right click element 
	    WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
	   //creating a obj for actions class 
	    Actions act=new Actions(driver);
	    act.contextClick(rightclick).perform();
	    Thread.sleep(3000);
	   //refresh the web page 
	    driver.navigate().refresh();
	    Thread.sleep(1000);
	   //identify double click element https://demo.guru99.com/test/drag_drop.html
	   WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
	   act.doubleClick(doubleclick).perform();
	   Thread.sleep(3000);
	  //close the browser 
	    driver.quit();
	    

	}

}
