package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectorLocator {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to the url
		driver.get("https://demowebshop.tricentis.com/");
		//identify search TF and pass the text
		driver.findElement(By.cssSelector("input[value=\"Search store\"]")).sendKeys("mobiles");
		//identify search button and click on it
		driver.findElement(By.cssSelector("input[type=\"submit\"]")).click();
		
		Thread.sleep(3000);
		//close the browser
		driver.quit();
	}
}
