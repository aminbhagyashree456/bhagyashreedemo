package assertion;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class hard_assurtion {
	WebDriver driver;
	@Test (priority=1)
	void setup() {
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	
	}
	@Test (priority=2)
	void title() {
		String expected_title = "My title";
		String Actual_title = driver.getTitle();
	//	if(expected_title.equals(Actual_title)) {
	//		System.out.println("test case pass");
	//	}
	//	else {
	//https://opensource-demo.orangehrmlive.com/web/index.php/auth/login		System.out.println("test case fail");
	//	}
		Assert.assertEquals(expected_title, Actual_title);
	}

	
}
