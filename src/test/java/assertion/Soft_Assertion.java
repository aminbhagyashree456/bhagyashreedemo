package assertion;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_Assertion {
	WebDriver driver;
	@Test
	void soft() {
		System.out.println("Testing start");
		SoftAssert Sa = new SoftAssert();
		Sa.assertEquals(123, 120);
		System.out.println("Test case end");
		Sa.assertAll();
	}
}
