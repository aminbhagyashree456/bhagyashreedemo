package assertion;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class practice_2 {
	WebDriver driver;
	SoftAssert softassert = new SoftAssert();
	
	@BeforeSuite
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	void login() {
		String Expcted_title = "google";
		String Actual_title = driver.getTitle();
		System.out.println(Actual_title);
		Assert.assertNotEquals(Expcted_title, Actual_title);
	
	}

}
