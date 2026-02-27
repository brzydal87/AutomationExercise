package pages.loginpage;

import common.utils.SelectUtils;
import enums.Title;
import models.Address;
import models.DateOfBirth;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;

import static common.utils.WebElementUtils.fillFieldWithText;

public class CreateCustomerPage extends BasePage<CreateCustomerPage> {

    @FindBy(css= "#uniform-id_gender1")
    private WebElement MrTitle;

    @FindBy(css = "#uniform-id_gender2")
    private WebElement MrsTitle;

    @FindBy(css = "#password")
    private WebElement passwordInput;

    @FindBy(css = "#first_name")
    private WebElement firstNameInput;

    @FindBy(css = "#last_name")
    private WebElement lastNameInput;

    @FindBy(css = "select#days")
    private WebElement daysSelect;

    @FindBy(css = "select#months")
    private WebElement monthsSelect;

    @FindBy(css = "select#years")
    private WebElement yearsSelect;

    @FindBy(css = "input#address1")
    private WebElement firstAddressInput;

    @FindBy(css = "select#country")
    private WebElement countrySelect;

    @FindBy(css = "input#state")
    private WebElement stateInput;

    @FindBy(css = "input#city")
    private WebElement cityInput;

    @FindBy(css = "input#zipcode")
    private WebElement zipCodeInput;

    @FindBy(css = "input#mobile_number")
    private WebElement phoneNumberInput;

    private By createAccountBtn = By.xpath("//button[@data-qa='create-account']");

    public CreateCustomerPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public By pageMarker() {
        return createAccountBtn;
    }

    public CreateCustomerPage selectTitle(Title title) {
        if (title.equals(Title.Male))
            MrTitle.click();
        else
            MrsTitle.click();
        return this;
    }

    public CreateCustomerPage enterPassword(String password) { //TODO create silent password?
        fillFieldWithText(passwordInput, password);
        return this;
    }

    public CreateCustomerPage enterFirstName(String firstName) {
        fillFieldWithText(firstNameInput, firstName);
        return this;
    }

    public CreateCustomerPage enterLastName(String lastName) {
        fillFieldWithText(lastNameInput, lastName);
        return this;
    }

    public AccountConfirmationPage clickCreateAccountBtn() {
        getElement(createAccountBtn).click();
        return new AccountConfirmationPage(driver);
    }

    public CreateCustomerPage selectDateOfBirth(DateOfBirth dateOfBirth) {
        new SelectUtils(daysSelect).selectByValue(dateOfBirth.getDay());
        new SelectUtils(monthsSelect).selectByValue(dateOfBirth.getMonth());
        new SelectUtils(yearsSelect).selectByValue(dateOfBirth.getYear());
        return this;
    }

    public CreateCustomerPage selectCountry(Address country) {
        new SelectUtils(countrySelect).selectByVisibleText(country.getCountry().getCountryName());
        return this;
    }

    public CreateCustomerPage enterAddress(Address address) {
        fillFieldWithText(firstAddressInput, address.getAddress());
        return this;
    }

    public CreateCustomerPage enterState(String state) {
        fillFieldWithText(stateInput, state);
        return this;
    }

    public CreateCustomerPage enterCity(String city) {
        fillFieldWithText(cityInput, city);
        return this;
    }

    public CreateCustomerPage enterZipCode(String zipCode) {
        fillFieldWithText(zipCodeInput, zipCode);
        return this;
    }

    public CreateCustomerPage enterPhoneNumber(String phoneNumber) {
        fillFieldWithText(phoneNumberInput, phoneNumber);
        return this;
    }

}
