package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingLinkTextLocator {

	
		public static void main(String[] args) throws InterruptedException {
			 //launch the browser
				WebDriver driver=new ChromeDriver();
				//maximize the browser
				driver.manage().window().maximize();
				//navigate to url
				driver.get("https://www.facebook.com/");
				Thread.sleep(3000);
				//identify forgotten password link & click on it
				driver.findElement(By.linkText("Forgotten password?")).click();
				//close the browser
				driver.quit();

	}

}
