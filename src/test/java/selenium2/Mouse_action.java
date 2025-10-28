package selenium2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_action {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Actions mouse=new Actions(driver);
		Thread.sleep(1000);
		WebElement button = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		Thread.sleep(3000);
		mouse.doubleClick(button).build().perform();

	}

}
