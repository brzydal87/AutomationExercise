package pages.homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;

public class HomePage extends BasePage<HomePage> {

    @FindBy(xpath = "//i[contains(@class,'fa-user')]/following-sibling::b")
    public WebElement UserName;

    public HomePage(WebDriver driver) {
        super(driver);
        acceptCookiesIfPresent();
    }

    @Override
    public By pageMarker() {
        return By.cssSelector("#slider");
    }

    public WebElement getUserName() {
        return UserName;
    }
}
