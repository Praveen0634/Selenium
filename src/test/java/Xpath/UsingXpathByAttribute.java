package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class UsingXpathByAttribute {
	public static void main(String[] args) throws InterruptedException {
	//launch the browser 
     WebDriver driver= new ChromeDriver();
     //maximize the browser
     driver.manage().window().maximize();
    
     //navigating to an application
     driver.get("https://www.facebook.com/");
     //identify un TF and pass the text
     driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]")).sendKeys("Praveen");
     //identify pswd TF and pass the text
     driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("nani063");
     //identify login button and click on it 
     driver.findElement(By.xpath("//button[@type='submit']")).click();
     Thread.sleep(3000);
     //close the browser
     driver.quit();
}
}
