package page_object_model;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class page1 {
	WebDriver driver;
	page1(WebDriver driver){
		this.driver = driver; //Globe variable is used here
	}
	// Here all xpath are stored for the model to work
	By user = By.xpath("//input[@name='username']");
	By password =By.xpath("//input[@name='password']");
	By login = By.xpath("//button[@type='submit']");
	
	public void username(String name) {
		driver.findElement(user).sendKeys(name);
	}
	public void password(String pin) {
		driver.findElement(password).sendKeys(pin);
	}
	public void log() {
		driver.findElement(login).click();
	}

}
