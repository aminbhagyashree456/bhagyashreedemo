package selenium_day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class linktest_practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//driver.findElement(By.linkText("Placement")).click();(link text example)
		driver.findElement(By.xpath("//li[text()='Placement']")).click(); //(text example)

	}

}
