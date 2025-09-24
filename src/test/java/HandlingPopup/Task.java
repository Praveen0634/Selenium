package HandlingPopup;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task {
   public static void main(String[] args) throws InterruptedException, IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://shoppersstack.com/");
	Thread.sleep(15000);
	 Actions act= new Actions(driver);
	act.moveToElement(driver.findElement(By.xpath("//a[@id=\"kids\"]"))).perform();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//a[text()='T-Shirts']"));
	Thread.sleep(3000);
	act.click(driver.findElement(By.xpath("//img[@alt=\"Boys Printed Pure Cotton T Shirt \"]"))).perform();
	Thread.sleep(3000);
	driver.findElement(By.id("compare")).click();
	Set<String> handle = driver.getWindowHandles();
	for (String s : handle) {
		driver.switchTo().window(s);
		 if(driver.getTitle().contains("Amazon.in")) {
			 driver.manage().window().maximize();
			 Thread.sleep(3000);
			 driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile"+Keys.ENTER);
			 Thread.sleep(3000);
			TakesScreenshot ts= (TakesScreenshot)driver;
			File src=ts.getScreenshotAs(OutputType.FILE);
			File dest=new File("./praveen/Amazon.png");
			FileUtils.copyFile(src, dest);
		 }
		
	}
	driver.quit();
	
	
	
}
}
