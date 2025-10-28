package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox_practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		List<WebElement>box = driver.findElements(By.xpath("//input[@class='radioButton']"));
		for (WebElement i:box) {
			if(i.isSelected()==false) {
				i.click();
				Thread.sleep(2000);
			}
		}
		

	}

}
