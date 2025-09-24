package UsingActionClass;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseAction_MouseHovering_Scrolling {

	public static void main(String[] args) throws InterruptedException {
	//launch the browser	
		WebDriver driver= new ChromeDriver();
	//maximize the browser	
		driver.manage().window().maximize();
	//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//navigate to application	
		driver.get("https://www.amazon.in/");
	//creating obj for actions class	
		 Actions act=new Actions(driver);
		WebElement mousehovering = driver.findElement(By.xpath("//span[text()='Prime']"));
	//mouse hovering on element	
		act.moveToElement(mousehovering).perform();
		Thread.sleep(3000);
	//identify element and click on it	
		driver.findElement(By.xpath("//a[text()='Join Prime Now']")).click();
		Thread.sleep(3000);	
	//scroll by amount
	    act.scrollByAmount(0, 1000).perform();
	//scroll to element  
	    WebElement scroll = driver.findElement(By.xpath("//div[@class=\"nav-logo-base nav-sprite\"]"));
	   act.scrollToElement(scroll).perform();
	   Thread.sleep(3000);
	 //close the browser  
	   driver.quit();
	   
		

	}
     
}
