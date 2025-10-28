package selenium_day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator {

	public static void main(String[] args) {
		//How to open Browser with the selenium?
		//Selenium is the webdriver tool. It help to open a browser.
		
		WebDriver driver=new ChromeDriver();//it help to open the browser.
		
		
		
		
		//How to open a website in the browser with the help of selenium?
		
		driver.get("https://www.facebook.com/");
		
		
		
		
		//How to maximize the browser with the help of selenium?
		
		driver.manage().window().maximize();
		
		//How to find element with the help of id attribute.(id locator)
		
		driver.findElement(By.id("email")).sendKeys("aminbhagyashree456@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("Bhagya@123"); 
		//(sendkey is using for writing id name and password for any textbox)

	}

}
