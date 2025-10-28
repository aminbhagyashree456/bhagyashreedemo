package selenium2;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_method {

	public static void main(String[] args) throws InterruptedException {
		//	What is get method?
		//When we try to fetch something, we use different get method.
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/"); //To open any particular URL we use get method.
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//Get title:
		//we use get title of any page.
		
		String title=driver.getTitle();
		System.out.println(title);
		
		//Window id:
		//To fetch the id of any particular tab
		
		String onewindowid=driver.getWindowHandle();
		System.out.println(onewindowid);
		Thread.sleep(2000);
		
		//Windows handles:
		driver.findElement(By.xpath("//a[text()='Instagram']")).click();
		System.out.println(driver.getWindowHandles());
		Thread.sleep(1000);
		System.out.println(driver.getPageSource());
		
		//Browser command:
		//driver.close();
		driver.quit();
		

	}

}
