package testNG;

import org.testng.annotations.Test;

public class UsingPriorityFlag_DependsOnMethod {
   @Test(priority=2, dependsOnMethods = "register")
   public void login() {
	   System.out.println("log");
   }
   @Test(priority = 1)
   public void register() {
	   System.out.println("reg");
   }
   @Test(priority=3,invocationCount = 3,dependsOnMethods = "login")
   public void create() {
	   System.out.println("create");
   }
   
}
