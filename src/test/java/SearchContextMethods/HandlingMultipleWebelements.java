package SearchContextMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWebelements {
	 public static void main(String[] args) throws InterruptedException {
			//launch the browser
		 WebDriver driver=new ChromeDriver();
		 //maximize the browser
		 driver.manage().window().maximize();
		 //navigate to url
		 driver.get("https://www.facebook.com/");
		 Thread.sleep(3000);
		 //identify all links
		 List<WebElement> links=driver.findElements(By.xpath("//a"));
		 for (WebElement e : links) {
			 System.out.println(e.getText());
			
		}
		 //quit the browser
		 driver.quit();

	}

}
