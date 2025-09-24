package ListenersUtilization;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BasicClassUtility.BaseClass;


@Listeners(ListenersUtility.Listeners.class)

public class Listenerstest extends BaseClass{
    @Test
    public void demo() {
		 System.out.println("listeners test");
        Assert.fail();
    }
    @Test(dependsOnMethods = "demo")
    public void demo1() {
    	System.out.println("demo1");
    }
    
}
