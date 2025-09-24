package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByContains {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		//Identify forgotten password link and click on it
		//Using Xpath by contains --> Using text
		driver.findElement(By.xpath("//a[contains(text(),'Fo')]")).click();
		driver.findElement(By.xpath("//input[contains(@placeholder,'Email a')]")).sendKeys("abc");
		driver.findElement(By.xpath("//button[contains(@id,'di')]")).click();
		Thread.sleep(3000);
		driver.quit();
	}
}

