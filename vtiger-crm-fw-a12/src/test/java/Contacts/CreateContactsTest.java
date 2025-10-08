package Contacts;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateContactsTest {
	public static void main(String[] args) throws InterruptedException {
		//open browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//Login
		driver.get("http://localhost:8888/");
		
		//Enter UserName
		WebElement un= driver.findElement(By.name("user_name"));
		un.sendKeys("admin");
		
		//Enter Password
		WebElement pwd = driver.findElement(By.name("user_password"));
		pwd.sendKeys("manager");
		
		//Click LogIn
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(3000);
		
		//create contact
		 driver.findElement(By.linkText("Contacts")).click();
		 driver.findElement(By.cssSelector("img[alt='Create Contact...']")).click();
		 String lastName="Parijat";
		WebElement lastNameField= driver.findElement(By.name("lastname"));
		    lastNameField.sendKeys(lastName);
		    
		    driver.findElement(By.xpath("//input[contains(@value,'Save')]"));
		      
		    
		 
	}
}
