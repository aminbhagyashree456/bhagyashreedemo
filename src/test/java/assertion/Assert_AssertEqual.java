package assertion;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_AssertEqual {
	
	WebDriver driver;
	@Test
	void Assernotequal() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
//		String Expctedtitle = "Orangehrm";
//		String Actualtitle = driver.getTitle();
//		System.out.println(Actualtitle);
//		Assert.assertNotEquals(Expctedtitle, Actualtitle);
		
		Assert.assertFalse(123==124);
	}
	

	
}
