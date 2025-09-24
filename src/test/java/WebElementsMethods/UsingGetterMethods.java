package WebElementsMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetterMethods {
public static void main(String[] args) throws InterruptedException {
	//lunch the browser
	WebDriver driver=new ChromeDriver();
	//maximize the browser
	driver.manage().window().maximize();
	//navigate to thje application
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	Thread.sleep(3000);
	//identify the element
	WebElement button = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
	//fetch the text
	System.out.println("text :"+button.getText());
	//fetch the tag name
	System.out.println("tagName :"+button.getTagName());
	//fetch the  Attribute value 
	System.out.println("Attribute :"+button.getAttribute("type"));
	//fetch the size of element
	System.out.println("Size :"+button.getSize());
	//fetch the location of element
	System.out.println("Location :"+button.getLocation());
	//fetch the size and location of the element
	System.out.println(button.getRect().getDimension());
	System.out.println(button.getRect().getPoint());
	//fetch the css value
	System.out.println(button.getCssValue("color"));
 driver.quit();
	
}
}
