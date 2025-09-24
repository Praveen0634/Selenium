package HandlingPopup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingHiddenDivisionPopup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
           WebDriver driver =new ChromeDriver(); 
           driver.manage().window().maximize();
           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
           driver.get("https://www.makemytrip.com/");
           driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
           driver.findElement(By.xpath("//label[@for=\"fromCity\"]")).click();
         
           Thread.sleep(3000);
           driver.findElement(By.xpath("//input[@placeholder=\"From\"]")).sendKeys("hyderabad");
           Thread.sleep(3000);
           driver.findElement(By.id("react-autowhatever-1-section-0-item-0")).click();
           driver.findElement(By.id("toCity")).click();
           driver.findElement(By.xpath("//input[@placeholder=\"To\"]")).sendKeys("delhi");
           Thread.sleep(3000);
           driver.findElement(By.id("react-autowhatever-1-section-0-item-0")).click();
           Thread.sleep(3000);
           driver.findElement(By.xpath("//div[@class=\"DayPicker-Week\"]//p[contains(text(),'27')]/following-sibling::p[text()='5,449']")).click();
           Thread.sleep(3000);
           driver.findElement(By.xpath("//div[@data-cy=\"returnArea\"]")).click();
           driver.findElement(By.xpath("//div[@class=\"DayPicker-Week\"]//p[text()='6']/following-sibling::p[text()='11,944']")).click();
           driver.findElement(By.xpath("//div[@class=\"flt_fsw_inputBox flightTravllers inactiveWidget \"]")).click();
       	Thread.sleep(3000);
       	driver.findElement(By.xpath("//ul[@class=\"guestCounter font12 darkText gbCounter\"]//li[@data-cy=\"adults-2\"]")).click();
    	Thread.sleep(3000);
           driver.findElement(By.xpath("//ul[@class=\"guestCounter font12 darkText gbCounter\"]//li[@data-cy=\"children-1\"]")).click();
       	Thread.sleep(3000);
        driver.findElement(By.xpath("//button[text()='APPLY']")).click();
    	Thread.sleep(3000);
             driver.findElement(By.xpath("//a[text()='Search']")).click();
         	Thread.sleep(3000);
         	driver.quit();
	}

}
