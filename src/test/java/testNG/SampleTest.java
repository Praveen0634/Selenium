package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
   @Test
   public void sel() {
	   System.out.println("message");
	   Reporter.log("message");
	   Reporter.log("message",true);
   }
}
