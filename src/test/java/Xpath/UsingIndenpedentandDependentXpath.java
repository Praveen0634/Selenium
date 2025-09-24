package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIndenpedentandDependentXpath {
	
		public static void main(String[] args) throws InterruptedException {

			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com/");
			
			WebElement header=driver.findElement(By.xpath("//h2"));
			
			System.out.println(header.getText());
			
			driver.findElement(By.xpath("//input[contains(@title,\"Search\")]")).sendKeys("toys");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[@class=\"_2iLD__\"]")).click();
			Thread.sleep(1000);
			System.out.println(driver.findElement(By.xpath("//a[contains(@title,\"sky\")]/../a[@class=\"DMMoT0\"]/div[@class=\"hl05eU\"]/div[@class=\"Nx9bqj\"]	\r\n"
					+ "")).getText());
			driver.quit();
			
				}


	}


