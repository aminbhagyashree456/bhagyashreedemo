package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class with_text_practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//a[text()='Forgotten password?']")).click();//(This is by text example.)
		//driver.findElement(By.xpath("//input[contains(@name,'pa')]")).sendKeys("Bhagya.123");//(This is example of contains).
		driver.findElement(By.xpath("//a[starts-with(@href,'/pages')]")).click();//(This is the example of starts_with).

	}

}
