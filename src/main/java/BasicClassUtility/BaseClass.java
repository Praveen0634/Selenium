package BasicClassUtility;




import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
      @BeforeSuite
      public void bs() {
    	  System.out.println("bs- con with the db");
    	 
      }
      @AfterSuite
      public void as() {
    	  System.out.println("as-dis con with the db");
      }
      @BeforeTest
      public void bt() {
    	  System.out.println("bt-configuring parallel exe");
      }
      @AfterTest
      public void at() {
    	  System.out.println("at-configuring parallel exe ");
      }
      @BeforeClass
      public void bc() {
    	  System.out.println("bc-launch");
    	  
      }
      @AfterClass
      public void ac() {
    	  System.out.println("ac-launch");
    	  
      }
      @BeforeMethod
      public void bm() {
    	  System.out.println("test script");
      }
      @AfterMethod
      public void am() {
    	  System.out.println("test script");
      }
}
