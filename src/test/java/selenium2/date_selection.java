package selenium2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class date_selection {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		while(true) {
			if(driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText().equals("January 2025")) {
				break;
			}
			driver.findElement(By.xpath("//span[text()='Prev']")).click();
			Thread.sleep(1000);
		}
		driver.findElement(By.xpath("//a[text()='19']")).click();
		
	}

}
