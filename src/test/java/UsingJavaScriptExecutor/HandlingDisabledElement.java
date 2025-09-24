package UsingJavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisabledElement {
             public static void main(String[] args) throws InterruptedException {
				WebDriver driver=new ChromeDriver();
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.get("file:///C:/Users/Praveen/OneDrive/Desktop/SampleLoginwebpage.html");
				WebElement untf = driver.findElement(By.id("User"));
				JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("arguments[0].value=arguments[1]",untf,"selenium");
			//identify enabling 	
				WebElement can = driver.findElement(By.id("cancel"));
				js.executeScript("arguments[0].checked=true",can);
				can.click();
				Thread.sleep(3000);
				driver.quit();
			}
}
