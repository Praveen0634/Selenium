package TestNGClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import BasicClassUtility.BaseClass;

public class NavigateTOSwiggy extends BaseClass {
	@Parameters("browser")
	 @Test(groups = "ft")
	    public void swiggy(String BROWSER) throws InterruptedException {
		WebDriver driver= null;
    	if(BROWSER.equals("chrome")) {
    		driver=new ChromeDriver();
    	}
    	else if(BROWSER.equals("edge")) {
    		driver=new EdgeDriver();
    		}
    	else if(BROWSER.equals("firefox")) {
    		driver=new FirefoxDriver();
    	}
    	else {
    		driver=new ChromeDriver();
    	}
    
	    	driver.manage().window().maximize();
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    	driver.get("https://www.swiggy.com/restaurants");
	    	Thread.sleep(3000);
	    	//System.out.println("swiggy");
	    	Reporter.log("swigge",true);
	    	driver.quit();
	    }
	   
}
