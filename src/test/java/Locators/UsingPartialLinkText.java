package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingPartialLinkText {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to the url
		
		driver.get("https://demowebshop.tricentis.com/");
		//identify login link and click on it
		driver.findElement(By.partialLinkText("Log"));
		Thread.sleep(3000);
		//close the browser
		driver.quit();
	}

}
