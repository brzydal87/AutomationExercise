package steps;

import io.qameta.allure.Step;
import models.Customer;
import org.openqa.selenium.WebDriver;
import pages.homepage.HomePage;
import pages.loginpage.SignInLoginPage;

public class SignInLogInSteps extends BaseSteps {

    public SignInLogInSteps(WebDriver driver) {
        super(driver);
    }

    @Step("User performs log in with customer: {0}")
    public HomePage performLogIn(Customer customer) {
        return new SignInLoginPage(driver)
                .enterLoginEmail(customer.getEmail())
                .enterPassword(customer.getPassword())
                .clickLogInButton();
    }

    @Step("User creates customer: {customer}")
    public HomePage performSignUp(Customer customer) {
        return new SignInLoginPage(driver)
                .enterSignUpName(customer.getName())
                .enterSignUpEmail(customer.getEmail())
                .clickSignUpButton()
        //CreateAccountPage
                .selectTitle(customer.getTitle())
                .enterPassword(customer.getPassword())
                .enterFirstName(customer.getFirstName())
                .enterLastName(customer.getLastName())
                .selectDateOfBirth(customer.getDateOfBirth())
                .enterAddress(customer.getAddress())
                .selectCountry(customer.getAddress())
                .enterState(customer.getAddress().getState())
                .enterCity(customer.getAddress().getCity())
                .enterZipCode(customer.getAddress().getZipCode())
                .enterPhoneNumber(customer.getMobileNumber())
                .clickCreateAccountBtn()
        //AccountConfirmationPage
                .clickContinueBtn();
    }
}
