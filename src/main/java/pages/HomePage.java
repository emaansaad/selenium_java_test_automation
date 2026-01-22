package pages;
import utils.Framework;
import base.BasePage;
import org.openqa.selenium.By;

public class HomePage extends BasePage {
    // Data
    private final By activeHomeStyleLocator = By.cssSelector("li>a[href=\"/\"]");
    private final By loggedInAsLocator = By.cssSelector("ul>li:nth-of-type(10)>a");
    private final By deleteAccountLocator = By.cssSelector("[class=\"fa fa-trash-o\"]");
    private final By logOutLocator = By.cssSelector("[class=\"fa fa-lock\"]");
    // Methods
    public HomePage(Framework myFramework) {
        super(myFramework);
    }
    public HomePage openHomePage(String url) {
        myFramework.navigateTo(url);
        return this;
    }
    // Check Home Page is Active
    public boolean isHomePageActive() {
        return isItemActive(activeHomeStyleLocator);
    }

}
