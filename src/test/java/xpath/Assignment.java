package xpath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://medimention.com/");
		driver.manage().window().maximize();
		//driver.findElement(By.xpath("//input[@placeholder='Your Name']")).sendKeys("Bhagyashree");
		//driver.findElement(By.xpath("//input[@placeholder='Your e-mail']")).sendKeys("aminbhagyashree456@gmail.com");
		//driver.findElement(By.xpath("//input[@placeholder='Your Phone Number']")).sendKeys("9898989");
		List<WebElement>Name=driver.findElements(By.xpath("//input[@name='name']"));
		Name.get(0).sendKeys("Bhagyashree");
		Name.get(1).sendKeys("Bhagyashree");
		List<WebElement>email=driver.findElements(By.xpath("//input[@name='email']"));
		email.get(0).sendKeys("aminbhagyashree456@gmail.com");
		email.get(1).sendKeys("aminbhagyashree456@gmail.com");
		List<WebElement>phone=driver.findElements(By.xpath("//input[@name='phone']"));
		phone.get(0).sendKeys("989803488");
		phone.get(1).sendKeys("989803488");
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}
