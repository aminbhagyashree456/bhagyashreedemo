package selenium2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class date_selection2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		
		WebElement month =driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		Select dropdown = new Select(month);
		Thread.sleep(1000);
		dropdown.selectByIndex(0);
		
		WebElement year=driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select selectYear = new Select(year);
		Thread.sleep(1000);
		selectYear.selectByValue("2024");
		
		driver.findElement(By.xpath("//a[text()='10']")).click();
		Thread.sleep(2000);
		driver.quit();
		
		
		
		
		

	}

}
