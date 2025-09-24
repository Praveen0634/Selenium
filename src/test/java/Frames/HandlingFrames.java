package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrames {

	public static void main(String[] args) throws InterruptedException {
               WebDriver driver=new ChromeDriver();
               driver.manage().window().maximize();
               driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
               driver.get("https://www.zomato.com/hyderabad/restaurants/review");
               Thread.sleep(3000);
               driver.findElement(By.xpath("//a[contains(text(),'Log in')]")).click();
               Thread.sleep(3000);
               driver.switchTo().frame("auth-login-ui");
               Thread.sleep(3000);
               driver.findElement(By.xpath("sc-60vv3c-0 gmdLhr sc-fPXMVe iHUNmi")).sendKeys("9640398455");
               Thread.sleep(3000);
               driver.findElement(By.className("sc-rbbb40-1 cLEXmC sc-re4bd0-1 bKymEa")).click();
               driver.switchTo().defaultContent();
               
               driver.quit();
	}

}
