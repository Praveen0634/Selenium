package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsoultePath {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
	 WebDriver driver=new ChromeDriver();
	 //maximize the browser
	 driver.manage().window().maximize();
	 //navigate to url
	 driver.get("file:///C:/Users/Praveen/OneDrive/Desktop/SampleLoginwebpage.html");
	 Thread.sleep(3000);
	 //identify user TextField
	 driver.findElement(By.xpath("./html/body/input[1]")).sendKeys("Praveen");
	 Thread.sleep(3000);
	 //identify password 
	 driver.findElement(By.xpath("./html/body/input[2]")).sendKeys("Nani063");
	 Thread.sleep(3000);
	 //identify forget password
	driver.findElement(By.xpath("//a")).click();
	 //quit the browser
	 driver.quit();
	}

}
