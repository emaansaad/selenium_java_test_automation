package pages;

import utils.Framework;
import base.BasePage;
import org.openqa.selenium.By;

public class AccountCreatedPage extends BasePage {
    // Data
    private final By accountCreatedTextLocator = By.cssSelector("h2[data-qa=\"account-created\"]>b");
    private final By continueButtonLocator = By.cssSelector("[data-qa=\"continue-button\"]");

    // Methods
    public AccountCreatedPage(Framework myFramework) {
        super(myFramework);
    }

    // Validate Account Created Message
    public String readAccountCreatedMessage() {
        return myFramework.readText(accountCreatedTextLocator);
    }

    // Click Continue Button
    public HomePage clickContinue(){
        myFramework.click(continueButtonLocator);
        return new HomePage(myFramework);
    }
}
