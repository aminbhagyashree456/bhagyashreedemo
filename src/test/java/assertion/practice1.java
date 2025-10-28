package assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class practice1 {
	WebDriver driver;
	@Test (priority=1)
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	@Test (priority=2)
	void title() {
		String Exp_title ="orangehrm";
		String Act_title = driver.getTitle();
		System.out.println(Act_title);
		Assert.assertNotEquals(Exp_title, Act_title);
		
	}
	@Test (priority=4)
	void admin() {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Assert.fail();
		
	}
	@Test(priority=3)
	void title1() {
		String Exptitle = "OrangeHRM";
		String Acttitle = driver.getTitle();
		System.out.println(Acttitle);
		Assert.assertEquals(Exptitle, Acttitle);
		
	}
	@Test(priority=5)
	void assert1() {
		Assert.assertFalse(123==124);
		Assert.assertTrue(123<=123);
	}
}
