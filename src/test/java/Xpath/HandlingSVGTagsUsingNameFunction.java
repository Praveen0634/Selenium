package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSVGTagsUsingNameFunction {

	public static void main(String[] args) throws InterruptedException {
		//launching the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to application
		driver.get("https://www.flipkart.com/");
	   //identify the elements
		driver.findElement(By.name("q")).sendKeys("mobile");
		driver.findElement(By.xpath("//*[name()='svg'][@width='24']")).click();
		Thread.sleep(3000); 
		//close the browser
		driver.quit();
		
		

	}

}
