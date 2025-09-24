package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchDataFromPropertyFile {



	public static void main(String[] args) throws IOException, InterruptedException {
		 
		//step 01: convert physical file to java obj
		 FileInputStream fis=new FileInputStream("./src/test/resources/data.proprites");
		//step 02: create an obj for properties
		 Properties prop=new Properties();
		//step 03: load the data from java obj to prop obj
		 prop.load(fis);
		//step 04: fetch the data from prop obj using key
		 String data = prop.getProperty("url");
		 String data1 = prop.getProperty("browser");
		 String data2 = prop.getProperty("username");
		 String data3 = prop.getProperty("password");
		 String data4 = prop.getProperty("timeouts");

		 System.out.println(data);
		 System.out.println(data1);
		 System.out.println(data2);
		 System.out.println(data3);
		 System.out.println(data4);
		 
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get(data);
		 driver.findElement(By.id("email")).sendKeys(data2);
		 driver.findElement(By.id("pass")).sendKeys(data3);
		 driver.findElement(By.name("login")).click();
		 long a=Long.parseLong(data4);
		  Thread.sleep(a);
		  driver.quit();
		 
		 

	}

}
