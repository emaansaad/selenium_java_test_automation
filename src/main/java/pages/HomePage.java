package pages;
import utils.Framework;
import base.BasePage;
import org.openqa.selenium.By;
import pages.LoginPage;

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

    // Go to SignUp/Login Page
    public LoginPage clickSignUpLoginButton(){
        return goToLoginPage();
    }

    // Read Logged In as User
    public String readLoggedInAsUser(){
        return myFramework.readText(loggedInAsLocator);
    }

    public AccountDeletedPage clickDeleteAccountButton(){
        myFramework.click(deleteAccountLocator);
        return new AccountDeletedPage(myFramework);
    }
    public LoginPage logOut(){
        myFramework.click(logOutLocator);
        return new LoginPage(myFramework);
    }
}
