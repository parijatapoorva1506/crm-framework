package pom_extra;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	public  CartPage (WebDriver driver) {
		
		PageFactory.initElements(driver,this);
	}
	//declaration
	
	@FindBy(xpath ="//button[@class='btn_primary btn_inventory')")
	private WebElement cart;
	
	public WebElement getcart() {
		return cart;
	

	}

}
