package selenium_day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class css_selector {

	public static void main(String[] args) throws InterruptedException {
		// We have multiple css selector, they have different selector or writing style
		//1.Tag id
		//2.Tag class
		//3.Tag attribute
		//4. Tag class attribute
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		//How to use css selector tag id?
		//"tag name#id name"
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input#email")).sendKeys("aminbhagyashree456@gmail.com");
		Thread.sleep(2000);
		
		//how to use tage class
		//tagname.classvalue
		//driver.findElement(By.cssSelector(".inputtext _55r1 _6luy _9npi")).sendKeys("Bhagya.123");
		
		//How to use tag attribute?
		//Tagename[attribute name='attribute value']
		driver.findElement(By.cssSelector("input[name='pass']")).sendKeys("Bhagya.123");
		Thread.sleep(2000);
		
	
		//how to use tag class attribute?
		//tagname.classname[attribute name='attribute value']
		driver.findElement(By.cssSelector("button._42ft _4jy0 _6lth[name='login']")).click();
		
		

	}

}
