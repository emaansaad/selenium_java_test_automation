package pages;

import utils.Framework;
import base.BasePage;
import org.openqa.selenium.By;

public class AccountDeletedPage extends BasePage {
    // Data
    private final By accountDeletedTextLocator =By.cssSelector("[data-qa=\"account-deleted\"]");
    private final By continueButtonLocator = By.cssSelector("[data-qa=\"continue-button\"]");
    private final String URL = "https://automationexercise.com/delete_account";

    // Methods
    public AccountDeletedPage(Framework myFramework){
        super(myFramework);
    }
    public String readAccountDeletedMessage(){
        return myFramework.readText(accountDeletedTextLocator);
    }
    public HomePage clickContinueButton(){
        myFramework.click(continueButtonLocator);
        return new HomePage(myFramework);
    }
}
