package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath1 {

	public static void main(String[] args) throws InterruptedException {
		//1.absolute x-path:
		  //it is also known as full x-path(it is a tool/locator).
		  //Eg: (https://uncodemy.com/course/java-full-stack-using-react-training-course-in-noida)
		
		//2.relative x-path:
		  //It is also known as partial x-path.
		  //Eg: //input[@id='password']
		
		//Which x-path we are using in industry?
		 //Relative x-path we use in industry
		 //Reason 1: In absolute x-path if there is some minor change in code and design the previous x-path would be
		            //incorrect.
		            //As it depends on the all nodes/tags.it start from the nodes.
		            //Relative x-path it is very rare we change the attribute or tag name.
		 //Reason 2: Relative x-path is faster as it directly jump to the main tag and attribute.
		
		//How to use relative x-path?
		//Basic syntax of the x-path.
		//tag name [@attribute name='attribute value']
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		driver.quit();
		

	}

}
