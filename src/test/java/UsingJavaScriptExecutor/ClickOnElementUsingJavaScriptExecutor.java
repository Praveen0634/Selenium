package UsingJavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnElementUsingJavaScriptExecutor {

	public static void main(String[] args) throws InterruptedException {
             WebDriver driver=new ChromeDriver();
             driver.manage().window().maximize();
             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
             driver.get("https://www.amazon.in/");
            WebElement searchT = driver.findElement(By.id("twotabsearchtextbox"));
           WebElement searchB = driver.findElement(By.id("nav-search-submit-button"));
           JavascriptExecutor js=(JavascriptExecutor)driver;
           js.executeScript("arguments[0].value=arguments[1]",searchT,"mobile");
           Thread.sleep(3000);
           js.executeScript("arguments[0].click()",searchB);
           Thread.sleep(3000);
           driver.quit();
	}

}
