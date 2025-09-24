package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingImplicityWait {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to appli
		driver.get("https://shoppersstack.com/");
	   //identify element and click on it 
		driver.findElement(By.id("loginBtn")).click();
	Thread.sleep(1000);
	//close the browser
		driver.quit();
	}
}
	
	
	
	


