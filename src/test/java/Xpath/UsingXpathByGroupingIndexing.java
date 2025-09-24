package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByGroupingIndexing {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("(//input)[3]")).sendKeys("selenium");
		driver.findElement(By.xpath("(//input)[4]")).sendKeys("abc");
		driver.findElement(By.xpath("//button")).click();
		Thread.sleep(3000);
		driver.quit();
	}

}
