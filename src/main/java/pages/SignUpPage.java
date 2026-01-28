package pages;

import utils.Framework;
import base.BasePage;
import org.openqa.selenium.By;
import pojoClasses.SignUpData;
public class SignUpPage extends BasePage {
    // Data
    private final By enterAccountInfoLocator = By.cssSelector("div>h2.title>b");
    private final By maleButtonLocator = By.cssSelector("#id_gender1");
    private final By femaleButtonLocator = By.cssSelector("#id_gender2");
    private final By nameLocator = By.cssSelector("#name");
    private final By emailLocator = By.cssSelector("#email");
    private final By passwordLocator = By.cssSelector("#password");
    private final By dayOfBirthSelectLocator = By.cssSelector("#days");
    private final By monthOfBirthSelectLocator = By.cssSelector("#months");
    private final By yearOfBirthSelectLocator = By.cssSelector("#years");
    private final By newsLetterCheckBoxLocator = By.cssSelector("#newsletter");
    private final By offersCheckBoxLocator = By.cssSelector("input[name=\"optin\"]");
    private final By firstNameLocator = By.cssSelector("#first_name");
    private final By lastNameLocator = By.cssSelector("#last_name");
    private final By companyLocator = By.cssSelector("#company");
    private final By address1Locator = By.cssSelector("#address1");
    private final By address2Locator = By.cssSelector("#address2");
    private final By countrySelectLocator = By.cssSelector("#country");
    private final By stateLocator = By.cssSelector("#state");
    private final By cityLocator = By.cssSelector("#city");
    private final By zipcodeLocator = By.cssSelector("#zipcode");
    private final By mobileNumberLocator = By.cssSelector("#mobile_number");
    private final By createAccountLocator = By.cssSelector("button[data-qa=\"create-account\"]");

    public SignUpPage(Framework myFramework) {
        super(myFramework);
    }
    // Methods
    /* --------------- Validate Page --------------- */
    public String readSignUpPageHeader(){
       return myFramework.readText(enterAccountInfoLocator);
    }

    /* --------------- Fill Sign Up Page Elements --------------- */
    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("male")) {
            myFramework.checkBox_radioButtonSelect(maleButtonLocator);
        } else {
            myFramework.checkBox_radioButtonSelect(femaleButtonLocator);
        }
    }
    public void setName(String name){
        if (name.equalsIgnoreCase("")) {
            myFramework.sendKeys(nameLocator, name);
        }
    }
    public void setEmail(String email){
        if (email.equalsIgnoreCase("")) {
            myFramework.sendKeys(emailLocator, email);
        }
    }
    public void setPassword(String password){
        myFramework.sendKeys(passwordLocator, password);
    }
    public void setBirthDate(int dayOfBirth,  int monthOfBirth, int yearOfBirth){
        myFramework.selectDropdownByValue(dayOfBirthSelectLocator, String.valueOf(dayOfBirth));
        myFramework.selectDropdownByValue(monthOfBirthSelectLocator, String.valueOf(monthOfBirth));
        myFramework.selectDropdownByValue(yearOfBirthSelectLocator, String.valueOf(yearOfBirth));
    }
    public void selectNewsLetterCheckBox(){
        myFramework.checkBox_radioButtonSelect(newsLetterCheckBoxLocator);
    }
    public void selectOffersCheckBox(){
        myFramework.checkBox_radioButtonSelect(offersCheckBoxLocator);
    }
    public void setFirstName(String firstName){
        myFramework.sendKeys(firstNameLocator, firstName);
    }
    public void setLastName(String lastName){
        myFramework.sendKeys(lastNameLocator, lastName);
    }
    public void setCompany(String company){
        myFramework.sendKeys(companyLocator, company);
    }
    public void setAddress1(String address1){
        myFramework.sendKeys(address1Locator, address1);
    }
    public void setAddress2(String address2){
        myFramework.sendKeys(address2Locator, address2);
    }
    public void setCountry(String country){
        myFramework.selectDropdownByValue(countrySelectLocator, country);
    }
    public void setState(String state){
        myFramework.sendKeys(stateLocator, state);
    }
    public void setCity(String city){
        myFramework.sendKeys(cityLocator, city);
    }
    public void setZipcode(String zipcode){
        myFramework.sendKeys(zipcodeLocator, zipcode);
    }
    public void setMobileNumber(String mobileNumber) {
        myFramework.sendKeys(mobileNumberLocator, mobileNumber);
    }

    /* --------------- Go to Account Created Page --------------- */
    public AccountCreatedPage clickCreateAccount(){
        myFramework.click(createAccountLocator);
        return new AccountCreatedPage(myFramework);
    }

    /**
     * Fills the sign-up form using data from SignUpData object and creates a new account.
     *
     * @param data SignUpData object containing all sign-up information
     * @return AccountCreatedPage after successful sign-up
     */
    public AccountCreatedPage signUp(SignUpData data) {
        selectGender(data.getGender());
        setName(data.getName());
        setEmail(data.getEmail());
        setPassword(data.getPassword());
        setBirthDate(data.getDayOfBirth(), data.getMonthOfBirth(), data.getYearOfBirth());

        if (data.isNewsletter()) {
            selectNewsLetterCheckBox();
        }

        if (data.isOffers()) {
            selectOffersCheckBox();
        }
        setFirstName(data.getFirstName());
        setLastName(data.getLastName());
        setCompany(data.getCompany());
        setAddress1(data.getAddress1());
        setAddress2(data.getAddress2());
        setCountry(data.getCountry());
        setState(data.getState());
        setCity(data.getCity());
        setZipcode(data.getZipcode());
        setMobileNumber(data.getMobileNumber());

        return clickCreateAccount();
    }

}
