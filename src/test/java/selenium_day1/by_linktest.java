package selenium_day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class by_linktest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Instagram")).click();
		Thread.sleep(5000);
		//driver.findElement(By.xpath("//a[text()='Forgot password?']")).click();
		driver.findElement(By.partialLinkText("Forgot")).click();
		//driver.quit();for close all browser windows
		//driver.close();for close first windows another window not closed. 
	}

}
