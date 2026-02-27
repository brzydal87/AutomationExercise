package pages.loginpage;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;
import pages.homepage.HomePage;

import static common.utils.WebElementUtils.clickElement;
import static common.utils.WebElementUtils.fillFieldWithText;

public class SignInLoginPage extends BasePage<SignInLoginPage> {

    @FindBy(xpath = "//input[@data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    private WebElement loginBtn;

    @FindBy(xpath = "//input[@data-qa='signup-name']")
    private WebElement signupNameInput;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement signupEmailInput;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signupBtn;

    @FindBy(xpath = "//p[contains(@style,'color: red;')]")
    public WebElement errorMessage;

    public SignInLoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public By pageMarker() {
        return By.xpath("//input[@data-qa='signup-email']");
    }

    public SignInLoginPage enterLoginEmail(String email){
        fillFieldWithText(loginEmailInput, email);
        return this;
    }

    @Step("User enters password: {0}") //TODO add hiding sensitive inputs in report
    public SignInLoginPage enterPassword(String password){
        fillFieldWithText(loginPasswordInput, password);
        return this;
    }

    public HomePage clickLogInButton() {
        clickElement(loginBtn);
        return new HomePage(driver);
    }

    public SignInLoginPage enterSignUpName(String name){
        fillFieldWithText(signupNameInput, name);
        return this;
    }

    public SignInLoginPage enterSignUpEmail(String email){
        fillFieldWithText(signupEmailInput, email);
        return this;
    }

    public CreateCustomerPage clickSignUpButton() {
        clickElement(signupBtn);
        return new CreateCustomerPage(driver);
    }
}
