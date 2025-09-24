package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassNameLocator {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		 WebDriver driver=new ChromeDriver();
		 //maximize the browser
		 driver.manage().window().maximize();
		 //navigate to url
		 driver.get("https://www.facebook.com/");
		
		 //identify user TextField & pass the text
		driver.findElement(By.className("inputtext")).sendKeys("Praveen");
		 
		 
		 //identify password  & pass the text
		 driver.findElement(By.className("_9npi")).sendKeys("Nani063");
		 
		 
		 //identify login button & click on it 
		 driver.findElement(By.className("_6lth")).click();
		 Thread.sleep(3000);
		 
		 //close the browser
		 driver.quit();
	}

}
