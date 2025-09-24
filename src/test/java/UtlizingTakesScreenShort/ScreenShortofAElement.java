package UtlizingTakesScreenShort;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShortofAElement {

	public static void main(String[] args) throws InterruptedException, IOException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to application
		driver.get("https://www.flipkart.com/");	
		Thread.sleep(3000);
		//take screenshot of the webpage
		//step1 : downcast takescreenshot<i>with the weddriver<i>
		      WebElement ele = driver.findElement(By.xpath("//img[@title=\"Flipkart\"]"));		
		//step2 : take screenshot and store it in  tmep file
	  File src =ele.getScreenshotAs(OutputType.FILE);
		//step3 : create a new empty file
		 File dest=new File("./praveen/Flipkart.png");
		//step4 : copy the screenshot from src to dest
           FileUtils.copyFile(src, dest);
		//close the browser
		 driver.quit();

	}

}
