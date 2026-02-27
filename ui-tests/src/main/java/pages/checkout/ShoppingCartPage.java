package pages.checkout;

import io.qameta.allure.Step;
import models.ProductShoppingCart;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import pages.checkout.shoppingcarttable.ShoppingCartProductRow;

import java.time.Duration;
import java.util.List;

public class ShoppingCartPage extends BasePage<ShoppingCartPage> {

    private By proceedCheckoutBtn = By.cssSelector("a.check_out");

    @FindBy(css = "tbody tr")
    public List<WebElement> listOfProducts;

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public By pageMarker() {
        return proceedCheckoutBtn;
    }

    @Step("User proceeds to Checkout")
    public CheckoutPage clickProceedCheckoutBtn() {
        getElement(proceedCheckoutBtn).click();
        return new CheckoutPage(driver);
    }

    public List<ProductShoppingCart> getProductsTableData() {
        waitForProductsToLoad();
        return listOfProducts.stream()
                .map(row -> new ShoppingCartProductRow(driver, row).getCartRow())
                .toList();
    }

    public ShoppingCartPage removeProductFromBasketByName(List<ProductShoppingCart> products) {
        products.forEach(this::removeProductFromBasketByName);
        return this;
    }

    public ShoppingCartPage removeProductFromBasketByName(ProductShoppingCart productName) {
        int listSizeBeforeRemoval = listOfProducts.size();
        waitForProductsToLoad();
        listOfProducts.stream()
                .map(row -> new ShoppingCartProductRow(driver, row))
                .filter(row -> row.getCartRow().getName().equals(productName.getName()))
                .findFirst()
                .orElseThrow()
                .removeFromBasket();

        webWaitsUtils.waitUntil(ExpectedConditions
                .numberOfElementsToBeLessThan(By.cssSelector("tbody tr"), listSizeBeforeRemoval), Duration.ofSeconds(5));

        return new ShoppingCartPage(driver);
    }

    public int getAddedProductsListSize() {
        return listOfProducts.size();
    }

    public void waitForProductsToLoad() {
        webWaitsUtils.waitUntil(ExpectedConditions
                .numberOfElementsToBeMoreThan(By.cssSelector("tbody tr"), 0), Duration.ofSeconds(5));
    }
}
