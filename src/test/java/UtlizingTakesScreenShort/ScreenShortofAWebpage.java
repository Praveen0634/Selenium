package UtlizingTakesScreenShort;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShortofAWebpage {

	public static void main(String[] args) throws InterruptedException, IOException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to application
		driver.get("https://www.swiggy.com/restaurants");
		
		Thread.sleep(3000);
		//take screenshot of the webpage
		//step1 : downcast takescreenshot<i>with the weddriver<i>
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		//step2 : take screenshot and store it in  tmep file
	  File src =ts.getScreenshotAs(OutputType.FILE);
		//step3 : create a new empty file
		 File dest=new File("./praveen/Swiggy.png");
		//step4 : copy the screenshot from src to dest
		 FileHandler.copy(src, dest);
           FileUtils.copyFile(src, dest);
		//close the browser
		 driver.quit();

	}

}
