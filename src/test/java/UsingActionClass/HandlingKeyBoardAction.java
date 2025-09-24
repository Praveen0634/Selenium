package UsingActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingKeyBoardAction {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
	    WebDriver driver= new ChromeDriver();
	   //maximize the browser 
	    driver.manage().window().maximize();
	   //implicit wait 
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   //navigate to application 
	    driver.get("https://www.facebook.com/");
	   //identify right click element 
	    WebElement user = driver.findElement(By.id("email"));
	    Actions act=new Actions(driver);
	    act.moveToElement(user).click().sendKeys("selenium").perform();
	   	   Thread.sleep(2000);
	   	   act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
	   	   Thread.sleep(3000);
	  //close the browser 
	    driver.quit();
	    

	}

}
