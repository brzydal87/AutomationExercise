package pages.loginpage;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;
import pages.homepage.HomePage;

public class AccountConfirmationPage extends BasePage<AccountConfirmationPage> {

    @FindBy(xpath = "//a[@data-qa='continue-button']")
    private WebElement continueBtn;

    public AccountConfirmationPage(WebDriver driver) {
        super(driver);
    }
    @Override
    public By pageMarker() {
        return By.xpath("//h2[@data-qa='account-created']");
    }

    @Step("User clicks on Continue button")
    public HomePage clickContinueBtn() {
        continueBtn.click();
        return new HomePage(driver);
    }
}
