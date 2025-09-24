package PomUtilization;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PomClass.PomFbPage;

public class FbLogin {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		PomFbPage l = new PomFbPage(driver);
		l.getName("Selenium");
		Thread.sleep(1000);
		l.getEmail("Selenium@123");
		Thread.sleep(1000);
		l.getPassword("1324");
		Thread.sleep(1000);
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		l.getName("Selenium");
		Thread.sleep(1000);
		l.getEmail("Selenium@123");
		Thread.sleep(1000);
		l.getPassword("1324");
		Thread.sleep(1000);
			l.getButton();
		driver.quit();

	}

}
