package selenium2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Upload_file {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		WebElement upload = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		Thread.sleep(1000);
		upload.sendKeys("C:\\Users\\LC-148\\eclipse-workspace\\seleniumproject1\\target\\test-classes\\selenium2");
		Thread.sleep(2000);
		driver.manage().window().minimize();
		

	}

}
