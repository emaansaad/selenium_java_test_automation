package base;

import org.testng.Assert;
import pages.AccountCreatedPage;
import pages.HomePage;
import pages.LoginPage;
import pages.SignUpPage;
import pojoClasses.SignUpData;
import pojoClasses.SignUpForm;
import utils.Framework;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.Helper;

public abstract class BaseTest {
    protected Framework framework;
    protected HomePage homePage;

    @BeforeMethod
    public void setUp(){
        String browser = Helper.getProperty("config","browser");
        framework = new Framework(browser);
        homePage = new HomePage(framework);
        homePage.openHomePage(Helper.getProperty("config","baseUrl"));
    }

    @AfterMethod
    public void tearDown(){
        this.framework.quitDriver();
    }

}
