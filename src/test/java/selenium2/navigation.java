package selenium2;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigation {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		URL myurl = new URL("https://www.facebook.com/");
		//driver.get(myurl); //accept url in string formate only.
		
		driver.navigate().to(myurl); //It is alternate option of get. it is accept both string and object format.
		//we use to open any particular browser.
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		
		driver.findElement(By.xpath("//a[text()='Messenger']")).click();
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		System.out.println(driver.getTitle());
		
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		
		driver.navigate().refresh();
		System.out.println(driver.getTitle());
		

	}

}
