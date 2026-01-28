package pages;

import pojoClasses.LoginForm;
import pojoClasses.SignUpForm;
import utils.Framework;
import base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage
{
    // Data
    private final By activeLoginStyleLocator = By.cssSelector("li>a[href=\"/login\"]");
    private final By newUserSignUp = By.cssSelector(".signup-form>h2");
    private final By signUpName = By.cssSelector("input[type=\"text\"]");
    private final By signUpEmail = By.cssSelector(".signup-form>form>input[type=\"email\"]");
    private final By signUpButton = By.cssSelector(".signup-form>form>button[type=\"submit\"]");
    private final By loginForm = By.cssSelector(".login-form>h2");
    private final By loginEmailLocator = By.cssSelector("[data-qa=\"login-email\"]");
    private final By loginPasswordLocator = By.cssSelector("[data-qa=\"login-password\"]");
    private final By loginButtonLocator = By.cssSelector("[data-qa=\"login-button\"]");
    private final By loginFromErrorMessageLocator = By.cssSelector("form[action=\"/login\"]>p");
    // Methods
    public LoginPage(Framework myFramework) {
        super(myFramework);
    }

    // Check Login Page is Active
    public boolean isLoginPageActive() {
        return isItemActive(activeLoginStyleLocator);
    }
    // Validate Sign up Message
    public String readSignUpMessage()
    {
       return myFramework.readText(newUserSignUp);
    }
    // Fill Sign Up Form
    public SignUpPage fillSignUpForm(SignUpForm formData)
    {
        myFramework.sendKeys(signUpName, formData.getName());
        myFramework.sendKeys(signUpEmail, formData.getEmail());
        myFramework.click(signUpButton);
        return new SignUpPage(myFramework);
    }
    // Validate Login Message
    public String readLoginMessage()
    {
        return myFramework.readText(loginForm);
    }
    // Fill Login Form
    public BasePage fillLoginForm(LoginForm loginData){
        myFramework.sendKeys(loginEmailLocator, loginData.getEmail());
        myFramework.sendKeys(loginPasswordLocator, loginData.getPassword());
        myFramework.click(loginButtonLocator);
        if(isLoginFailed())
            return this;
        else
            return new HomePage(myFramework);
    }
    // Read Incorrect User or Password Error Message
    public String readLoginFormErrorMessage()
    {
        return myFramework.readText(loginFromErrorMessageLocator);
    }
    // Read Current URL and check if it is still the Login Page
    public boolean isLoginFailed()
    {
        return myFramework.getCurrentUrl().contains("login");
    }

}
