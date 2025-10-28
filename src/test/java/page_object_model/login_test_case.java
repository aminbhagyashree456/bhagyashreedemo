package page_object_model;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class login_test_case {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@Test
	void login() {
		page_factory p = new page_factory(driver);
		p.email("Admin");
		p.password("admin123");
		p.login();
		
		String Expectedtitle ="OrangeHRM";
		String actualtitle = driver.getTitle();
		Assert.assertEquals(Expectedtitle, actualtitle);
		System.out.println(actualtitle);
	}

}
