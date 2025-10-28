package selenium2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class implicity {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(2000); //local command would be more preferable
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.manage().window().minimize();
		
		//Advantages of implicitlyWait:
		// 1. single time duration declaration
		// 2. It will not wait for maximum time, If available before the time.
		// 3. Applicable for all elements.
		// 4. easy to use
		
		
		//Disadvantages of implicitlyWait:
		//1. If time is not sufficient when it through exception.
		
		

	}

}
