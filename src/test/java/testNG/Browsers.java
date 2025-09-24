package testNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Browsers {
    @Test
    public void amazon() throws InterruptedException {
    	WebDriver driver=new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://www.amazon.in/");
    	Thread.sleep(3000);
    }
    @Test
    public void swiggy() throws InterruptedException {
    	WebDriver driver=new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://www.swiggy.com/restaurants");
    	Thread.sleep(3000);
    }
    @Test
    public void facebook() throws InterruptedException {
    	WebDriver driver=new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://www.facebook.com/");
    	Thread.sleep(3000);
    }
    @Test
    public void flipkart() throws InterruptedException {
    	WebDriver driver=new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://www.flipkart.com/");
    	Thread.sleep(3000);
    }
}
