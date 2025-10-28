package selenium2;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement screen = driver.findElement(By.xpath("//img[@alt='gp']"));
		
		File Screenshot = screen.getScreenshotAs(OutputType.FILE);
		
		File targetfile = new File("C:\\Users\\LC-148\\eclipse-workspace\\seleniumproject1\\src\\test\\java\\screenshot folder\\screenshot.png");
		
		Screenshot.renameTo(targetfile);

	}

}
