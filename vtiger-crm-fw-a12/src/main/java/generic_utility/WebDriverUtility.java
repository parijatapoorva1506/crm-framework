package generic_utility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

public class WebDriverUtility {

    // -------------------- 1️ Browser Handling & Synchronization --------------------

    public void maximizeWindow(WebDriver driver) {
        driver.manage().window().maximize();
    }

    public void minimizeWindow(WebDriver driver) {
        driver.manage().window().minimize();
    }

    public void refreshPage(WebDriver driver) {
        driver.navigate().refresh();
    }

    public void navigateToUrl(WebDriver driver, String url) {
        driver.navigate().to(url);
    }

    public void navigateBack(WebDriver driver) {
        driver.navigate().back();
    }

    public void navigateForward(WebDriver driver) {
        driver.navigate().forward();
    }

    public void waitForPageLoad(WebDriver driver) {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
    }

    public void implicitWait(WebDriver driver, int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public void waitForElementVisible(WebDriver driver, WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementClickable(WebDriver driver, WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForTitleContains(WebDriver driver, String titlePart) {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.titleContains(titlePart));
    }

    public String getTitle(WebDriver driver) {
        return driver.getTitle();
    }

    public String getCurrentUrl(WebDriver driver) {
        return driver.getCurrentUrl();
    }

    public void closeBrowser(WebDriver driver) {
        driver.close();
    }

    public void quitBrowser(WebDriver driver) {
        driver.quit();
    }

    // -------------------- 2️ Web Element, Mouse & Keyboard Actions --------------------

    public void clickElement(WebElement element) {
        element.click();
    }

    public void sendKeys(WebElement element, String value) {
        element.sendKeys(value);
    }

    public void clearTextField(WebElement element) {
        element.clear();
    }

    public String getText(WebElement element) {
        return element.getText();
    }

    public String getAttributeValue(WebElement element, String attr) {
        return element.getAttribute(attr);
    }

    public boolean isElementDisplayed(WebElement element) {
        return element.isDisplayed();
    }

    public boolean isElementEnabled(WebElement element) {
        return element.isEnabled();
    }

    public boolean isElementSelected(WebElement element) {
        return element.isSelected();
    }

    public void hover(WebDriver driver, WebElement element) {
        new Actions(driver).moveToElement(element).perform();
    }

    public void doubleClick(WebDriver driver, WebElement element) {
        new Actions(driver).doubleClick(element).perform();
    }

    public void rightClick(WebDriver driver, WebElement element) {
        new Actions(driver).contextClick(element).perform();
    }

    public void dragAndDrop(WebDriver driver, WebElement src, WebElement dest) {
        new Actions(driver).dragAndDrop(src, dest).perform();
    }

    public void sendKeysUsingActions(WebDriver driver, WebElement element, String value) {
        new Actions(driver).moveToElement(element).click().sendKeys(value).perform();
    }

    public void pressEnter(WebDriver driver) {
        new Actions(driver).sendKeys(Keys.ENTER).perform();
    }

    public void pressTab(WebDriver driver) {
        new Actions(driver).sendKeys(Keys.TAB).perform();
    }

    public void scrollIntoView(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollBy(WebDriver driver, int x, int y) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(" + x + "," + y + ");");
    }

    public void scrollToTop(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    public void scrollToBottom(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void mouseClickAtCoordinates(WebDriver driver, int x, int y) {
        new Actions(driver).moveByOffset(x, y).click().perform();
    }

    // -------------------- 3️ Alerts, Frames, Windows, Dropdowns, Screenshot --------------------

    public void handleAlertAccept(WebDriver driver) {
        driver.switchTo().alert().accept();
    }

    public void handleAlertDismiss(WebDriver driver) {
        driver.switchTo().alert().dismiss();
    }

    public String getAlertText(WebDriver driver) {
        return driver.switchTo().alert().getText();
    }

    public void switchToFrame(WebDriver driver, int index) {
        driver.switchTo().frame(index);
    }

    public void switchToFrame(WebDriver driver, String nameOrId) {
        driver.switchTo().frame(nameOrId);
    }

    public void switchToFrame(WebDriver driver, WebElement frameElement) {
        driver.switchTo().frame(frameElement);
    }

    public void switchToParentFrame(WebDriver driver) {
        driver.switchTo().parentFrame();
    }

    public void switchToDefaultContent(WebDriver driver) {
        driver.switchTo().defaultContent();
    }

    public void switchToWindow(WebDriver driver, String partialTitle) {
        Set<String> allWindows = driver.getWindowHandles();
        for (String id : allWindows) {
            driver.switchTo().window(id);
            if (driver.getTitle().contains(partialTitle)) {
                break;
            }
        }
    }

    public Set<String> getAllWindowHandles(WebDriver driver) {
        return driver.getWindowHandles();
    }

    public void selectByVisibleText(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
    }

    public void selectByValue(WebElement element, String value) {
        new Select(element).selectByValue(value);
    }

    public void selectByIndex(WebElement element, int index) {
        new Select(element).selectByIndex(index);
    }

    public void deSelectAll(WebElement element) {
        new Select(element).deselectAll();
    }

    public void takeScreenshot(WebDriver driver, String fileName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("./Screenshots/" + fileName + ".png");
        try {
            FileHandler.copy(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

	public void hoverOnElement(WebDriver driver,WebElement element) {
		Actions action=new Actions(driver);
		action.moveToElement(element).perform();
		
	}
	
	public void hoverAndClick(WebDriver driver,WebElement hoverelement ,WebElement clickElement) {
		Actions action=new Actions(driver);
		action.moveToElement(hoverelement).click(clickElement).build().perform();
		
	}
}