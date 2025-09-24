package testNG;

import org.testng.annotations.Test;

public class UsingPriorityFlag_InvocationCount {
   @Test(priority=2)
   public void login() {
	   System.out.println("log");
   }
   @Test(priority = 1)
   public void register() {
	   System.out.println("reg");
   }
   @Test(priority=3,invocationCount = 3)
   public void create() {
	   System.out.println("create");
   }
   
}
