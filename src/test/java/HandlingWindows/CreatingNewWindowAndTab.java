package HandlingWindows;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreatingNewWindowAndTab {

	public static void main(String[] args) throws InterruptedException {
	//launch the browser
		WebDriver driver=new ChromeDriver();
	//maximize the browser
		driver.manage().window().maximize();
	//imp wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//navigate to application
		driver.get("https://www.cars24.com/");
		Thread.sleep(3000);
	//create a new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(3000);
	//create a new tab
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(3000);
	//close the browser
		driver.quit();
		

	}

}
