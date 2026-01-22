package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.Set;

public class Framework {
    /* --------------- Data --------------- */
    private final WebDriver driver;
    private final int timeout = 10;

    //-------------- Methods ---------------
    public Framework(String browser){
        // Driver Initialization
        this.driver = switch (browser) {
            case "chrome" -> new ChromeDriver();
            // case "safari" -> new SafariDriver();
            // case "firefox" -> new FirefoxDriver();
            default -> throw new RuntimeException("Unsupported browser: " + browser);
        };
        // Browser Window Setup
        driver.manage().window().maximize();
    }

    public void navigateTo(String url){
        driver.navigate().to(url);
    }
    public void setImplicitWait(int timeout){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
    }
    /* --------------- Get Locator Attribute --------------- */
    public String getLocatorAttributeValue(By locator, String attribute){
        waitForElementVisibility(locator, timeout);
        return driver.findElement(locator).getAttribute(attribute);
    }
    /* --------------- Wait --------------- */
    public WebElement waitForElementVisibility(By locator, int timeout){
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public WebElement waitForElementToBeClickable(By locator, int timeout){
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
    public void fluentWait(By locator, int timeoutSeconds, int pollingMillis, String timeoutMessage){
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofSeconds(pollingMillis))
                .withMessage(timeoutMessage)
                .ignoring(NoSuchElementException.class);
        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /* --------------- Page Interactions --------------- */
    public String getPageTitle(){
        return driver.getTitle();
    }
    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public void click(By locator){
        waitForElementVisibility(locator, timeout);
        driver.findElement(locator).click();
    }
    public void rightClick(By locator){
        Actions actions = new Actions(driver);
        waitForElementVisibility(locator, timeout);
        actions.moveToElement(driver.findElement(locator)).contextClick().perform();
    }
    public void sendKeys(By locator, String text){
        waitForElementVisibility(locator, timeout);
        driver.findElement(locator).sendKeys(text);
    }
    public String readText(By locator){
        waitForElementVisibility(locator, timeout);
        return driver.findElement(locator).getText();
    }

    /* --------------- DropDown --------------- */
    public void selectDropdownByVisibleText(By locator, String text){
        waitForElementVisibility(locator, timeout);
        Select dropdown = new Select(driver.findElement(locator));
        dropdown.selectByVisibleText(text);
    }
    public void selectDropdownByValue(By locator, String value){
        waitForElementVisibility(locator, timeout);
        Select dropdown = new Select(driver.findElement(locator));
        dropdown.selectByValue(value);
    }
    public void selectDropdownByIndex(By locator, int index){
        waitForElementVisibility(locator, timeout);
        Select dropdown = new Select(driver.findElement(locator));
        dropdown.selectByIndex(index);
    }

    public void dragAndDrop(By source, By destination) {
        waitForElementVisibility(source, timeout);
        waitForElementVisibility(destination, timeout);
        Actions actions = new Actions(driver);
        actions.dragAndDrop(driver.findElement(source), driver.findElement(destination)).perform();
    }

    public void checkBox_radioButtonSelect(By locator){
        WebElement element = waitForElementToBeClickable(locator, timeout);
        if (!element.isSelected())
            element.click();
        else
            System.out.println("Checkbox/Radio Button is already selected");
    }
    public void uncheckCheckBox(By locator){
        waitForElementVisibility(locator, timeout);
        WebElement checkbox = driver.findElement(locator);
        if (checkbox.isSelected())
            checkbox.click();
        else
            System.out.println("Checkbox is not selected");
    }

    /* --------------- Switch to Window by a given Title --------------- */
    public void switchToWindowByTitle(String windowTitle){
        String currentWindow = driver.getWindowHandle();        // save the handle of the current window
        Set<String> handles = driver.getWindowHandles();        // get all window handles
        for (String handle : handles) {
            String title = driver.switchTo().window(handle).getTitle();
            if(title.equals(windowTitle)){
                return;
            }
        }
        driver.switchTo().window(currentWindow);    // back to current window if windowTitle is not found
    }

    /* --------------- Switch to Window by a given handle --------------- */
    public void switchToWindowByHandle(String windowHandle){
        driver.switchTo().window(windowHandle);
    }

    /* --------------- Close Current Window --------------- */
    public void closeCurrentWindow(){
        driver.close();
    }
    /* --------------- Navigate backwards & forward --------------- */
    public void navigateBack(){
        driver.navigate().back();
    }
    public void navigateForward(){
        driver.navigate().forward();
    }
    /* --------------- Refresh current page --------------- */
    public void refreshPage(){
        driver.navigate().refresh();
    }

    /* --------------- Scrolling to element --------------- */
    public void scrollToElement(By locator){
        Actions actions = new Actions(driver);
        WebElement element = waitForElementVisibility(locator, timeout);
        actions.scrollToElement(element).perform();
    }
    /* --------------- Accepting an Alert --------------- */
    public void acceptAlert(){
        driver.switchTo().alert().accept();
    }
    /* --------------- Accepting an Alert --------------- */
    public void dismissAlert(){
        driver.switchTo().alert().dismiss();
    }
    /* --------------- Accepting an Alert --------------- */
    public String getAlertText(){
        return driver.switchTo().alert().getText();
    }
    /* --------------- Accepting an Alert --------------- */
    public void sendTextToAlert(String text){
        driver.switchTo().alert().sendKeys(text);
    }
    /* --------------- close & Quit the Webdriver session --------------- */
    public void quitDriver(){
        driver.quit(); // quits the entire Webdriver session
    }


    // Screenshot
}
