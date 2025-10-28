package selenium_day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class finders {

	public static void main(String[] args) {
		// How to open the browser in selenium?
		WebDriver driver=new ChromeDriver();
		
		//How to open any website or browser with the help of seleneum
		driver.get("https://www.facebook.com/");
		
		//How to maximize a browser?
		driver.manage().window().maximize();
		
		//How to find out element with the help of id?
		driver.findElement(By.id("email")).sendKeys("aminbhagyashree456@gmail.com");

	}

}
