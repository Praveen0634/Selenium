package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingNear {
public static void main(String[] args) throws InterruptedException {
	//launch the browser
	WebDriver driver=new ChromeDriver();
	//maximize the browser
	driver.manage().window().maximize();
	//navigate to app
	driver.get("https://www.flipkart.com/");
	//identify cart
	WebElement cart = driver.findElement(By.linkText("Cart"));
	//using cart identify login button and click onit
	driver.findElement(RelativeLocator.with(By.linkText("Login")).near(cart)).click();
	Thread.sleep(3000);
	
	//close the browser
	driver.quit();
}
}
