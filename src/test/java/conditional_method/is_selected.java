package conditional_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class is_selected {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/reg/");
		driver.manage().window().maximize();
		WebElement Female = driver.findElement(By.xpath("//input[@value='1']"));
		Female.click();
		Thread.sleep(2000);
		WebElement Male = driver.findElement(By.xpath("//input[@value='2']"));
		Male.click();
		
		Thread.sleep(2000);
		System.out.println(Female.isSelected());
		System.out.println(Male.isSelected());
		Thread.sleep(2000);
		driver.close();
		
		

	}

}
