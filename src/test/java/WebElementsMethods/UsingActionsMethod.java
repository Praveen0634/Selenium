package WebElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingActionsMethod {

	public static void main(String[] args) throws InterruptedException {
		//lunch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to application
		driver.get("https://demowebshop.tricentis.com/");
		//identify the search text and enter data
		driver.findElement(By.name("q")).sendKeys("watch");
		Thread.sleep(3000);
		//claer the text
		driver.findElement(By.name("q")).clear();
		driver.findElement(By.name("q")).sendKeys("mobile");
		Thread.sleep(1000);
		//identify search button
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).submit();
		driver.findElement(By.id("As")).click();
		driver.findElement(By.id("Isc")).click();
		driver.findElement(By.id("Sid")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@class=\"button-1 search-box-button\"]")).click();
		Thread.sleep(3000);
           driver.quit();
	}

}
