package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class assignment1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		Actions keyboard =new Actions(driver);
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(1000);
		
		keyboard.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		keyboard.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		Thread.sleep(1000);
		
		driver.navigate().back();
		System.out.println(driver.getTitle());
		
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("bhagyashree");
		Thread.sleep(1000);
		keyboard.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		Thread.sleep(2000);
		
		
		List<WebElement>dropdown = driver.findElements(By.xpath("//div[text()='-- Select --']"));
		dropdown.get(0).click();
		driver.findElement(By.xpath("//div[text()='Admin']")).click();
		
	    dropdown =driver.findElements(By.xpath("//div[text()='-- Select --']"));
		dropdown.get(1).click();
		driver.findElement(By.xpath("//div[text()='Enabled']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()=' Reset ']")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("jobin sam");
		Thread.sleep(1000);
		
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		
		List<WebElement> PIM = driver.findElements(By.xpath("//input[@placeholder='Type for hints...']"));
		PIM.get(0).sendKeys("Spqoldv  Pxi  Jzay");
		PIM.get(1).sendKeys("A8DCo 4Ys 010Z");
		Thread.sleep(1000);
		
		WebElement jobtitle = driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[3]"));
		jobtitle.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Automation Tester']")).click();
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		System.out.println(driver.getTitle());
		
		
		
		
		
		
	}

}
