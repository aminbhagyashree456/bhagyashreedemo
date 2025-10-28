package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class assignment2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		
		
		WebElement username= driver.findElement(By.xpath("//input[@placeholder='Username']"));
		username.sendKeys("Admin");
		
		WebElement password= driver.findElement(By.xpath("//input[@placeholder='Password']"));
		password.sendKeys("admin123");
		
		WebElement login= driver.findElement(By.xpath("//button[@type='submit']"));
		login.click();
		
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		
		List <WebElement> username1 = driver.findElements(By.xpath("//input[@class='oxd-input oxd-input--active']"));
		username1.get(1).sendKeys("bhagyashree");
		
		Actions keyboard=new Actions(driver);
		keyboard.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		keyboard.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
		keyboard.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		WebElement EmpName= driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
		EmpName.sendKeys("Amin...");
		
		keyboard.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		keyboard.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
		keyboard.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		Thread.sleep(2000);
		
		WebElement reset=driver.findElement(By.xpath("//button[text()=' Reset ']"));
		reset.click();
		
		Thread.sleep(1000);
		driver.navigate().back();
		System.out.println(driver.getTitle());
		
		WebElement PIM = driver.findElement(By.xpath("//span[text()='PIM']"));
		PIM.click();
		
		List<WebElement> EmpName1 = driver.findElements(By.xpath("//input[@placeholder='Type for hints...']"));
		EmpName1.get(0).sendKeys("manav");
		keyboard.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		Thread.sleep(1000);
		
		List<WebElement> EmpId = driver.findElements(By.xpath("//input[@class='oxd-input oxd-input--active']"));
		System.out.println(EmpId.size());
		EmpId.get(1).sendKeys("15027");
		
		
		
		
	}

}
