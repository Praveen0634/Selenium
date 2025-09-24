package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNameLocator {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		 WebDriver driver=new ChromeDriver();
		 //maximize the browser
		 driver.manage().window().maximize();
		 
		 //navigate to url
		 driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		 Thread.sleep(10000);
		 //identify user TextField,
		driver.findElement(By.name("name")).sendKeys("Praveen");
		
		//identify email
		driver.findElement(By.name("email")).sendKeys("ailla@063");
		
		 
		 //identify password 
		 driver.findElement(By.name("password")).sendKeys("Nani063");
		 
		 
		 //identify login button & click on it 
		// driver.findElement(By.text("")).click();
		 Thread.sleep(3000);
		 
		 //close the browser
		 driver.quit();
	}

}
