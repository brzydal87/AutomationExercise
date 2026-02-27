package pages.common;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import common.utils.WebWaitsUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;
import pages.checkout.ShoppingCartPage;
import pages.homepage.HomePage;
import pages.loginpage.SignInLoginPage;
import pages.productspage.ProductsPage;

import java.time.Duration;
import java.util.function.Function;

public class NavigationBar {

    @FindBy(xpath = "//i[contains(@class,'fa-user')]")
    public WebElement UserName;

    @FindBy(xpath = "//i[contains(@class,'fa-trash-o')]")
    public WebElement DeleteCustomerBtn;

    private final WebDriver driver;
    private final WebWaitsUtils webWaitsUtils;

    public NavigationBar(WebDriver driver) {
        this.driver = driver;
        this.webWaitsUtils = new WebWaitsUtils(driver);
    }

    @Step("User navigates to: {0}")
    public <T extends BasePage<?>> T navigateToPage(NavigationPageLinks target) {

        By linkLocator = By.xpath(
                "//div[contains(@class,'shop-menu')]//a[contains(normalize-space(.), '"
                        + target.link.trim() + "')]"
        );

        //removeAdOverlays(driver);
        webWaitsUtils.waitForElementToBeClickable(linkLocator, Duration.ofSeconds(3)).click();

        T page = (T) target.factory.apply(driver);

        webWaitsUtils.waitUntilVisible(page.pageMarker(), 5);

        return page;
    }

    public enum NavigationPageLinks {

        HOME("Home", HomePage::new),
        PRODUCTS("Products", ProductsPage::new),
        SIGNIN("Signup / Login", SignInLoginPage::new),
        REMOVE("Delete Account", HomePage::new),
        CHART("Chart", ShoppingCartPage::new);

        public final String link;
        public final Function<WebDriver, BasePage<?>> factory;

        NavigationPageLinks(String link, Function<WebDriver, BasePage<?>> factory) {
            this.link = link;
            this.factory = factory;
        }
    }
}
