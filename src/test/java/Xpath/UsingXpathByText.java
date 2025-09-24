package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByText {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement header = driver.findElement(By.xpath("//h2"));
		System.out.println(header.getText());
		WebElement un = driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]"));
		un.sendKeys("selenium");
		WebElement pass = driver.findElement(By.xpath("//input[@type=\"password\"]"));
		pass.sendKeys("abc");
		driver.findElement(By.xpath("//button[.='Log in']")).click();
		Thread.sleep(3000);
		driver.quit();
	}
}

