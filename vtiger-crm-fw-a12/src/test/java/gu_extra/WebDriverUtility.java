package gu_extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class WebDriverUtility {

	Actions act;
	WebDriver driver;

	public WebDriverUtility(WebDriver driver) {
		this.driver = driver;
		this.act = new Actions(driver);

	}

	public void openUrl() {
		driver.get("http://loacalhost:8888");
	}

	public void hover(WebElement element) {
		act.moveToElement(element).perform();
	}

}
