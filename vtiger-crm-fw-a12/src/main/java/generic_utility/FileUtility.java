package generic_utility;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUtility {
	WebDriver driver=new ChromeDriver();
	WebDriverUtility wdUtil=new WebDriverUtility();
	
      //List of WebDriver Utility Class
	//BROWSER
	// 1. Maximize Window
	
	wdUtil.maximizeWindow(driver);
	
	// 2. Minimize Window
	
	wdUtil.minimizeWindow(driver);
	
	// 3.Current Page
	
	wdUtil.refreshPage(driver);
	
	// 4. Navvigate To Url
	
	wdUtil.navigateToUrl(driver,"https://localhost.8888");
	
	// 5. Until Page Fully Loads
	
	wdUtil.implicitWait(driver);
	
	// 6. Wait For Seconds
	
	wdUtil.implicitWait(driver,3000);
	
	// 7. Wait Until Element Visible
	
	wdUtil.waitForElementVisible(driver,element);
	
	// 8. Wait Until Element Clickable
	
	wdUtil.waitForElementClickable(driver,element);
	
	
	
	// 9. Wait until title contains text
	
	  wdUtil.waitForTitleContains(driver, "Dashboard");
	  
	                         
	
	// 10. Get current page title
	  
	wdUtil.getTitle(driver); 
	
	
	                          //  Web Element Basic Actions
	
	// 11. Click on element
	
	wdUtil.clickElement(element);  
	
	
	  
	
	// 12. Double-click element
	
	wdUtil.doubleClick(driver, element);   
	
	
	
	// 13. Right-click element
	
	wdUtil.rightClick(driver, element);
	
	
	// 14. Type text in text field
	
	wdUtil.sendKeys(element, "Apoorva"); 
	
	        
	
	// 15. Clear text field
	
	wdUtil.clearTextField(element); 
	
	
	// 16. Get visible text of element
	
	wdUtil.getText(element);    
	
	
	
	// 17. Get element attribute value
	
	wdUtil.getAttributeValue(element, "value"); 
	
	            
	
	// 18. Check if element displayed
	
	wdUtil.isElementDisplayed(element); 
	
	
	// 19. Check if element enabled
	
	wdUtil.isElementEnabled(element); 
	
	
	
	// 20. Check if element selected
	
	wdUtil.isElementSelected(element);    
	
	
	
	                 //  Advanced Mouse & Keyboard Actions
	                         
	
	// 21. Hover mouse on element
	
	wdUtil.hover(driver, element); 
	
	  
	// 22. Drag element and drop on target
	
	wdUtil.dragAndDrop(driver, source, target);  
	
	
	
	// 23. Type using Actions class
	
	wdUtil.sendKeysUsingActions(driver, element, "Testing"); 
	
	               
	
	// 24. Press Enter key
	
	wdUtil.pressEnter(driver);  
	
	
	
	// 25. Press Tab key
	
	wdUtil.pressTab(driver);  
	
	
	// 26. Scroll till element visible
	
	wdUtil.scrollIntoView(driver, element); 
	
	              
	
	// 27. Scroll down by pixel
	
	wdUtil.scrollBy(driver, 0, 400); 
	
	
	// 28. Scroll to top of page
	
	wdUtil.scrollToTop(driver);  
	
	
	// 29. Scroll to bottom of page
	
	wdUtil.scrollToBottom(driver);  
	
	
	// 30. Click at screen coordinates
	
	wdUtil.mouseClickAtCoordinates(driver, 200, 300);  
	
	
	
	                            //  Alerts, Frames, Windows
	                        
	
	// 31. Accept alert popup
	
	wdUtil.handleAlertAccept(driver); 
	
	
	// 32. Dismiss alert popup
	
	wdUtil.handleAlertDismiss(driver); 
	
	               
	
	// 33. Capture alert text
	
	wdUtil.getAlertText(driver);  
	
	
	// 34. Switch to frame by index
	
	wdUtil.switchToFrame(driver, 0);  
	
	
	
	// 35. Switch to frame by name/id
	
	wdUtil.switchToFrame(driver, "mainFrame");   
	
	
	
	// 36. Switch back to main content
	
	wdUtil.switchToDefaultContent(driver);   
	
	
	
	// 37. Move to parent frame
	
	wdUtil.switchToParentFrame(driver); 
	
	
	
	// 38. Switch to specific window
	
	wdUtil.switchToWindow(driver, "ChildWindow"); 
	
	
	
	// 39. Get all window handles
	
	wdUtil.getAllWindowHandles(driver); 
	
	
	                // Dropdown, Screenshot & Browser Control
	             
	
	// 40. Select dropdown by text
	
	wdUtil.selectByVisibleText(dropdown, "Admin"); 
	
	
	// 41. Select dropdown by value
	
	wdUtil.selectByValue(dropdown, "2");                       
	
	
	
	
	// 42. Select dropdown by index
	
	wdUtil.selectByIndex(dropdown, 1);
	
	
	
	// 43. Deselect all options
	
	wdUtil.deSelectAll(dropdown);  
	
	
	// 44. Capture screenshot
	
	wdUtil.takeScreenshot(driver, "HomePage");
	
	                   
	
	// 45. Get current page URL
	
	wdUtil.getCurrentUrl(driver);
	
	
	// 46. Close current browser tab
	
	wdUtil.closeBrowser(driver); 
	
	
	// 47. Quit all browser windows
	
	wdUtil.quitBrowser(driver);
	
	
	// 48. Refresh current page again
	
	wdUtil.refreshPage(driver);    
	
	
	
	// 49. Navigate back
	
	wdUtil.navigateBack(driver);                               
	

                    
	// 50. Navigate forward
	
	wdUtil.navigateForward(driver);
	
		 
	}
	
      



}
