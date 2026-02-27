package pages.productspage.modals;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;
import pages.checkout.ShoppingCartPage;
import pages.productspage.ProductsPage;

import java.time.Duration;

import static common.utils.WebElementUtils.clickElement;

public class AddedToChartModal extends BasePage {

    public By continueShoppingBtn = By.cssSelector("button.btn-success");

    @FindBy(xpath = "//div[@class='modal-content']//a[@href='/view_cart']")
    private WebElement viewChartLink;

    public AddedToChartModal(WebDriver driver) {
        super(driver);
        waitForDomReady();
    }

    @Step("User clicks on View Chart")
    public ShoppingCartPage clickViewChartLink() {
        clickElement(driver, viewChartLink);
        webWaitsUtils.waitUntilNotVisible(viewChartLink, Duration.ofSeconds(5));
        return new ShoppingCartPage(driver);
    }

    @Step("User clicks on Continue Shopping")
    public ProductsPage clickContinueShopping() {
        clickElement(getElement(continueShoppingBtn));
        webWaitsUtils.waitUntilNotVisible(viewChartLink, Duration.ofSeconds(5));
        return new ProductsPage(driver);
    }

    @Override
    public By pageMarker() {
        return continueShoppingBtn;
    }
}
