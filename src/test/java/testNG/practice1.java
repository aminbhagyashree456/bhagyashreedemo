package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class practice1 {
	WebDriver driver;
	@BeforeSuite
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		System.out.println("AppOpen");
	}
	@Test
	void login() {
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("aminbhagyashree456@gmail.com");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("Bhagya@123");
		driver.findElement(By.xpath("//button[@name='login']")).click();
		System.out.println("Login");
	}
	

}
