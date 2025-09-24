package WebElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingValidationsMethod {
public static void main(String[] args) throws InterruptedException {
	//launch the browser
	WebDriver driver=new ChromeDriver();
	//maximize the browser
	driver.manage().window().maximize();
	//navigate tom app
	driver.get("https://www.flipkart.com/");
	Thread.sleep(3000);
	//identify  search tf
	WebElement search= driver.findElement(By.name("q"));
	//check whether search tf is displayed on web page
	if (search.isDisplayed()) {
		search.sendKeys("mobiles");	
	}
	else {
		System.out.println("element is not displayed");
	}
	//identify search button
	WebElement button = driver.findElement(By.xpath("//*[name()='svg'][@width=\"24\"]"));
	Thread.sleep(3000);
      //check whether the search button is enabled if enabled click on it
	if(button.isEnabled()) {
		button.click();
	}else {
		System.out.println("search button not displayed");
	}
		
    //identify apple check box
	WebElement rButton = driver.findElement(By.xpath("//div[contains(text(),'Apple')]/../div[@class=\"XqNaEv\"]"));
	
		rButton.click();
		Thread.sleep(3000);
	if(rButton.isSelected()) {
		System.out.println("redio button is selected");
	}
	else {
		System.out.println("redio buttion is  not selected");
	}
	
	driver.quit();
	
		
	
}
}
