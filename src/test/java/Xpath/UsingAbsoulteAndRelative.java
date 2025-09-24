package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsoulteAndRelative {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
	 WebDriver driver=new ChromeDriver();
	 //maximize the browser
	 driver.manage().window().maximize();
	 //navigate to url
	 driver.get("file:///C:/Users/Praveen/OneDrive/Desktop/SampleLoginwebpage.html");
	 Thread.sleep(3000);
	 //identify user TextField
	 WebElement un=driver.findElement(By.xpath("./html/body/input[1]"));
	 un.sendKeys("Praveen");
	 Thread.sleep(3000);
	 //identify password 
	 WebElement pswd=driver.findElement(By.xpath("./html/body/input[2]"));
	 pswd.sendKeys("Nani063");
	 Thread.sleep(3000);
	 //identify forget password
	 WebElement fp=driver.findElement(By.xpath("./html/body/a"));
	 fp.click();
	 //quit the browser
	 driver.quit();
	}

}
