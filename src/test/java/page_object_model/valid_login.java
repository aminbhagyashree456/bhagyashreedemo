package page_object_model;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class valid_login {
	WebDriver driver;
	void setup() {
		driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	void login() {
		page1 p = new page1(driver); //called obj on no.9
		p.username("Admin");
		p.password("admin123");
		p.log();
		String expected =driver.getTitle();
		String actual =driver.getTitle();
		Assert.assertNotEquals(expected, actual);
		
	}
	
	void quit() {
		driver.quit();
		
	}
	

}
