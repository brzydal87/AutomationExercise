package tests;

import common.utils.AssertionUtils;
import common.utils.providers.DataProvider;
import constants.StringConstants;
import io.qameta.allure.Step;
import models.Customer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.homepage.HomePage;
import pages.loginpage.SignInLoginPage;

@ExtendWith(BaseTest.TestWatcher.class)
public class SignInLoginPageTests extends BaseTest {

    Customer customer = DataProvider.getCustomer();
    Customer randomCustomer = DataProvider.getRandomCustomer();

    @Test
    @Step("Verify User is able to login")
    @DisplayName("[TC] Positive path. Verify User is able to login using Valid credentials")
    public void User_can_add_products() {
        Customer randomCustomer3 = DataProvider.getRandomCustomer();
        context.registerForCleanup(randomCustomer3);
        customerClient.create(randomCustomer3);

        appSteps.commonSteps
                .navigateToSignInPage();
        appSteps.signInLogInSteps
                    .performLogIn(randomCustomer3)
                    .meanwhile(homePage -> AssertionUtils.verifyWebElementIsDisplayed(new HomePage(driver).getUserName()));
    }

    @Test
    @Step("Verify User is able to login")
    @DisplayName("[TC] Negative path. Verify User is able to login using invalid credentials")
    public void invalidPathLoginTest() {
        customer.setEmail("IncorrectEmail@email.com");

        appSteps.commonSteps
                .navigateToSignInPage();

        new SignInLoginPage(driver)
                .enterLoginEmail(customer.getEmail())
                .enterPassword(customer.getPassword())
                .clickLogInButton()
                .meanwhile(homePage ->
                        AssertionUtils.verifyWebElementTextEqualsTo(new SignInLoginPage(driver).errorMessage,
                                StringConstants.LogInErrorMessage));
    }

    @Test
    @Step("Verify User is able to sign up")
    @DisplayName("[TC] Positive path. Verify User is able to create account")
    public void createAccountTest() {
        context.registerForCleanup(randomCustomer);

        appSteps.commonSteps
                .navigateToSignInPage();
        appSteps
                .signInLogInSteps
                    .performSignUp(randomCustomer)
                    .meanwhile(homePage -> Assertions.assertEquals(new HomePage(driver).getUserName().getText(), randomCustomer.getName()));
    }
}
