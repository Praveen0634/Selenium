package WebElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIsSelectedMethod {
    public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		WebElement rb = driver.findElement(By.id("pollanswers-1"));
		Thread.sleep(3000);
		rb.click();
		if(rb.isSelected()) {
			System.out.println("rb is selected");
		}
		else {
			System.out.println("rb is not selected");
		}
		driver.quit();
	}
}
