package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Depenedency2 {
	@Test (priority =1, groups= {"regration"})
	void login() {
		System.out.println("login");
		Assert.assertEquals(121, 120);
		
	}
	@Test (priority = 2, groups= {"smoke"})
	void add_to_cart() {
		System.out.println("addtocart");
		Assert.assertEquals(110, 120);
	}
	@Test(priority=3, groups= {"sanity"})
	void payment() {
		System.out.println("payment");
		Assert.assertEquals(119, 119);
	}

}
