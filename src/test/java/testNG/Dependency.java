package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Dependency {
	@Test (priority =1)
	void login() {
		System.out.println("login");
		Assert.assertEquals(121, 120);
		
	}
	@Test (priority = 2)
	void add_to_cart() {
		System.out.println("addtocart");
		Assert.assertEquals(110, 120);
	}
	@Test(priority=3, dependsOnMethods = {"login"})
	void payment() {
		System.out.println("payment");
		Assert.assertEquals(119, 119);
	}

}
