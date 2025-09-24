package Synchronization;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
public class UsingFluentwait {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to appli
		driver.get("https://shoppersstack.com/");		

		//fluent wait
		FluentWait<WebDriver> wait1=new FluentWait<WebDriver>(driver);
		wait1.withTimeout(Duration.ofSeconds(10));
		wait1.pollingEvery(Duration.ofSeconds(1));
		wait1.ignoring(Exception.class);
		//conditions
		wait1.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("Email"))));
						Thread.sleep(3000);
	//close the browser
		driver.quit();
	}
}
	
	
	
	


