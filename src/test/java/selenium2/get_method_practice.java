package selenium2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class get_method_practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		String title=driver.getTitle();
		System.out.println(title);
		
		String onewindowid=driver.getWindowHandle();
		System.out.println(onewindowid);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[text()='Threads']")).click();
		System.out.println(driver.getWindowHandles());
		Thread.sleep(2000);
		System.out.println(driver.getPageSource());
		Thread.sleep(2000);
		driver.quit();
		
	
		

	}

}
