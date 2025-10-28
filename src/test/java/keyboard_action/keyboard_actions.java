package keyboard_action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboard_actions {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		Actions keyboardaction= new Actions(driver);
		driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("My name is Bhagyashree.");
		
		keyboardaction.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		keyboardaction.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		keyboardaction.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		keyboardaction.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

	}

}
