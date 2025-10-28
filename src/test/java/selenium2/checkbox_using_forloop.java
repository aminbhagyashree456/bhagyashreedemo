package selenium2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox_using_forloop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        
        // Store all checkboxes in a list
        List<WebElement> Checkboxes= driver.findElements(By.xpath("//input[@type='checkbox']"));
        
         //for loop
        for(int i=0; i<Checkboxes.size(); i++) {
        	WebElement Checkbox = Checkboxes.get(i);
        	if(Checkbox.isSelected()) {
        		Checkbox.click();
        		Thread.sleep(500);
        	}
        	
        	
        	
        }
        
        
        
        

	}

}
