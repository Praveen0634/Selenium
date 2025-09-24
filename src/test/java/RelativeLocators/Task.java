package RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {
   public static void main(String[] args) throws InterruptedException {
	//launch the browser
	   WebDriver driver=new ChromeDriver();
	   //maximize browser
	   driver.manage().window().maximize();
	   //navigate to appli
	   driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	   Thread.sleep(3000);
	   //identifying radio link and click
	   driver.findElement(By.linkText("Radio Button")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("attended")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("willin_b")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("btn")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("domain_c")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("mode_a")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("mode_f")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("mode_g")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.xpath("//input[@id=\"tog\"]/..")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.id("togglers")).click();
	   Thread.sleep(3000);
	   driver.findElement(By.xpath("//img[@class=\"w-[50%] m-auto\"]"));
	   Thread.sleep(3000);
	   driver.quit();
	   
}
}
