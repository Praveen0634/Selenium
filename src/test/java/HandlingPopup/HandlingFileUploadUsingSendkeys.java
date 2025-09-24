package HandlingPopup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUploadUsingSendkeys {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
           WebDriver driver =new ChromeDriver();
           driver.manage().window().maximize();
           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
           driver.get("https://the-internet.herokuapp.com/upload");
           driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\Praveen\\OneDrive\\Desktop\\Allotment Order p.pdf");
           
           Thread.sleep(3000);
           driver.quit();
	}

}
