package chrome_option;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Chrome_option1 {

	public static void main(String[] args) {
		ChromeOptions option=new ChromeOptions();
		//option.addArguments("--headless=new"); //Execute all things in back ends...
		
		//option.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		//to remove "Chrome is being controlled by the automated test software"...
		
		option.addArguments("--incognito");
		//to open in the incognito mode.
		
		WebDriver driver=new ChromeDriver(option);
		driver.get("https://medimention.com/");
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		

	}

}
