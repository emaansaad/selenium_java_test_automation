package base;

import pages.HomePage;
import pages.LoginPage;
import utils.Framework;
import org.openqa.selenium.By;

public abstract class BasePage {
    protected final Framework myFramework;
    // Navigation bar locators
    private final By homeLocator = By.cssSelector("[class=\"fa fa-home\"]");
    private final By productsLocator = By.cssSelector("[class=\"material-icons card_travel\"]");
    private final By cartLocator = By.cssSelector("[class=\"fa fa-shopping-cart\"]");
    private final By signUpLoginLocator = By.cssSelector("[class=\"fa fa-lock\"]");
    private final By testCasesLocator = By.cssSelector("a[href=\"/test_cases\"]>[class=\"fa fa-list\"]");
    private final By apiTestingLocator = By.cssSelector("a[href=\"/api_list\"]>[class=\"fa fa-list\"]");

    // Methods
    public BasePage(Framework myFramework) {
        this.myFramework = myFramework;
    }

    /* ----------- Navigation Bar Active Item Check ----------- */
    protected boolean isItemActive(By locator) {
        String style = myFramework.getLocatorAttributeValue(locator, "style");
        return style.contains("color: orange;");
    }
    // Navigation to Home Page
    public HomePage goToHomePage(){
        myFramework.click(homeLocator);
        return new HomePage(myFramework);
    }

    // Navigation to Signup/Login Page
    public LoginPage goToLoginPage(){
        myFramework.click(signUpLoginLocator);
        return new LoginPage(myFramework);
    }

    // TODO Navigation to Products Page
    // TODO Navigation to Carts Page
    // TODO Navigation to Test Cases Page
    // TODO Navigation to API Testing Page
}