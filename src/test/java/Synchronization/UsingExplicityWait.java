package Synchronization;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class UsingExplicityWait {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to appli
		driver.get("https://shoppersstack.com/");		
	   //identify element and click on it 
		 WebElement button = driver.findElement(By.id("loginBtn"));	    
		//Explicit wait using visibility of element
				WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.visibilityOf(button));				
				button.click();
		//Explicit wait using title contains
				wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
				System.out.println("got the Title");				
		//Explicit wait using Element click able
				driver.findElement(By.id("Email")).sendKeys("hyd100@gmail.com");
				driver.findElement(By.id("Password")).sendKeys("abc123");
				WebElement login = driver.findElement(By.id("Login"));				
				wait.until(ExpectedConditions.elementToBeClickable(login));				
				login.click();
				System.out.println("login button is clicked");
				Thread.sleep(3000);
	//close the browser
		driver.quit();
	}
}
	
	
	
	


