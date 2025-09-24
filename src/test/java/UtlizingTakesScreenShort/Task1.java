package UtlizingTakesScreenShort;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Task1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to application
		driver.get("https://www.myntra.com/");	
		Thread.sleep(3000);
		Actions act=new Actions(driver);
		   WebElement el = driver.findElement(By.xpath("//div[@class=\"desktop-navLink\"]/child::a[contains(text(),'Men')]"));
		act.moveToElement(el).perform();
		Thread.sleep(3000);
		 WebElement el1 = driver.findElement(By.xpath("//div[@class=\"desktop-navLink\"]//child::a[@data-reactid=\"31\"]"));
		 act.click(el1).perform();
		 Thread.sleep(3000);
		   WebElement el2 = driver.findElement(By.xpath("//span[@class=\"myntraweb-sprite sort-downArrow sprites-downArrow\"]"));
		   act.click(el2).perform();
		   Thread.sleep(3000);
		            driver.findElement(By.xpath("//input[@value=\"new\"]/..")).click();
		            Thread.sleep(3000);
		         
		           WebElement price = driver.findElement(By.xpath("//div[@class=\"product-productMetaInfo\"]/div[@class=\"product-price\"]/span/span[@class=\"product-strike\"]"));
		           System.out.println(price.getText());
		         //step1 : downcast takescreenshot<i>with the weddriver<i>
		   		TakesScreenshot ts=(TakesScreenshot)driver;
		   		
		   		//step2 : take screenshot and store it in  tmep file
		   	  File src =ts.getScreenshotAs(OutputType.FILE);
		   		//step3 : create a new empty file
		   		 File dest=new File("./praveen/Myntra.png");
		   		//step4 : copy the screenshot from src to dest
		   		 
		   		FileUtils.copyFile(src, dest);
		   
		  
		  
		 
		   
		//close the browser
		 driver.quit();

	}

}
