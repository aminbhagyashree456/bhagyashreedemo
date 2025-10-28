package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class withtext {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//a[text()='Forgot password?']")).click();
		//eg: //tag name[text()='text']
		//tag name[@attribute name='attribute value']
		//it is also known as inner
		
		//xpath with contains.
		// eg: //tag name[contains(@attribute name,'attribute value')]
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Ph')]")).sendKeys("aminbhagyashree456@gmail.com");
		
		//xpath with start-with.
		//eg: //tag name[starts-with(@attribute name,'attribute value')]
		driver.findElement(By.xpath("//span[starts-with(@class,'xvs91')]")).click();
		

	}

}
