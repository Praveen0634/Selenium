package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAxes {
	
		public static void main(String[] args) throws InterruptedException {

			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com/");
			
			WebElement header=driver.findElement(By.xpath("//h2"));
			
			System.out.println(header.getText());
			
			driver.findElement(By.xpath("//input[contains(@title,\"Search\")]")).sendKeys("mobile"+Keys.ENTER);
			Thread.sleep(1000);
			
			WebElement price = driver.findElement(By.xpath("//div[contains(text(),'IQOO Z10X 5G (Ultramarine, 128 GB)')]/ancestor::div[@class=\"yKfJKb row\"]/descendant::div[@class=\"Nx9bqj _4b5DiR\"]"));
			System.out.println(price.getText());
			
			driver.quit();
			
				}


	}


