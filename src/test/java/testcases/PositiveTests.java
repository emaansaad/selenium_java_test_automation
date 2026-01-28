package testcases;

import base.BasePage;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import pojoClasses.LoginForm;
import pojoClasses.SignUpData;
import pojoClasses.SignUpForm;
import utils.Helper;

public class PositiveTests extends BaseTest {
    @Test
    public void registerAndDeleteAccount_TC01(){
        // Precondition: Check Visibility of Home Page
        Assert.assertTrue(homePage.isHomePageActive());

        // STEP.1: go to Login Page
        LoginPage loginPage = homePage.goToLoginPage();
        // STEP.2: Verify New User Sign Up Message
        Assert.assertTrue(loginPage.readSignUpMessage().contains("New User Signup!"));

        // STEP.3: Fill Sign Up Form in LoginPage & Click Submit
        SignUpForm formData = Helper.getData("signupform", "validSignUpForm",SignUpForm.class);
        SignUpPage signUpPage = loginPage.fillSignUpForm(formData);

        // STEP.4: Verify Visibility of "Enter Account Information"
        Assert.assertTrue(signUpPage.readSignUpPageHeader().contains("ENTER ACCOUNT INFORMATION"));

        // STEP.5: Fill Sign Up Details
        SignUpData signUpData = Helper.getData("signup", "validSignUp",SignUpData.class);
        AccountCreatedPage accountCreatedPage = signUpPage.signUp(signUpData);

        // STEP.6: Verify Account Created is Visible
        Assert.assertTrue(accountCreatedPage.readAccountCreatedMessage().contains("ACCOUNT CREATED!"));

        // STEP.7: Go to Home Page & Verify Logged in as username is Visible
        HomePage loggedInHome =  accountCreatedPage.clickContinue();
        Assert.assertTrue(loggedInHome.readLoggedInAsUser().contains("Logged in as"));

        // STEP.8: Delete Account & Verify Account Deleted is Visible
        AccountDeletedPage accountDeletedPage = loggedInHome.clickDeleteAccountButton();
        Assert.assertTrue(accountDeletedPage.readAccountDeletedMessage().contains("ACCOUNT DELETED!"));
        accountDeletedPage.clickContinueButton();
    }

    @Test
    public void loginAndDeleteAccount_TC02(){
        // Preconditions
        Assert.assertTrue(homePage.isHomePageActive());
        HomePage newLoggedInUser = registerUser();
        newLoggedInUser.logOut();

        // STEP.1:
        LoginPage loginPage = homePage.goToLoginPage();
        Assert.assertTrue(loginPage.readLoginMessage().contains("Login to your account"));

        // STEP.2: Log in Valid User
        LoginForm loginForm = Helper.getData("login", "validUser2", LoginForm.class);
        BasePage loggedIn = loginPage.fillLoginForm(loginForm);
        // Check Logging In was successful and User Navigated to HomePage
        Assert.assertTrue(loggedIn instanceof HomePage);

        // Type Casting the result BasePage into HomePage
        HomePage loggedInHome = (HomePage) loggedIn;
        Assert.assertTrue(loggedInHome.readLoggedInAsUser().contains("Logged in as"));

        // STEP.3: Delete Account & Verify Account Deleted is Visible
        AccountDeletedPage accountDeletedPage = loggedInHome.clickDeleteAccountButton();
        Assert.assertTrue(accountDeletedPage.readAccountDeletedMessage().contains("ACCOUNT DELETED!"));
        accountDeletedPage.clickContinueButton();
    }

    @Test
    public void logoutTest_TC04(){
        // Preconditions
        Assert.assertTrue(homePage.isHomePageActive());

        // STEP.1:
        LoginPage loginPage = homePage.goToLoginPage();
        Assert.assertTrue(loginPage.readLoginMessage().contains("Login to your account"));

        // STEP.2: Log in Valid User
        LoginForm loginForm = Helper.getData("login", "validUser1", LoginForm.class);
        BasePage loggedIn = loginPage.fillLoginForm(loginForm);
        // Type Casting the result BasePage into HomePage
        HomePage loggedInHome = (HomePage) loggedIn;
        Assert.assertTrue(loggedInHome.readLoggedInAsUser().contains("Logged in as"));

        // Logout and check current page is LoginPage
        LoginPage newLogin = loggedInHome.logOut();
        Assert.assertTrue(newLogin.isLoginPageActive());
    }

}
