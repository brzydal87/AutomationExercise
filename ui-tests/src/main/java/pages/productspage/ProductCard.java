package pages.productspage;

import common.utils.JavaScriptUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BaseComponent;

import java.time.Duration;

public class ProductCard extends BaseComponent {

    public ProductCard(WebDriver driver, WebElement root) {
        super(driver, root);
    }

    public String getName() {
        return root.findElement(By.cssSelector("div.productinfo > p")).getText();
    }

    public String getPrice() {
        String productPriceWithCurrency = root.findElement(By.cssSelector("div.productinfo > h2")).getText();
        String[] productPrice = productPriceWithCurrency.split("\\s+");
        return productPrice[productPrice.length - 1];
    }

    public void addToCart() {
        JavaScriptUtils.scrollIntoView(driver, root);

        Actions actions = new Actions(driver);

        WebElement singleProducts = root.findElement(By.className("single-products"));
        actions.moveToElement(singleProducts).pause(800).perform();   // 800ms – animacja na tej stronie lubi dłużej

        WebElement addToCartBtn = waits.waitUntil(ExpectedConditions.elementToBeClickable(root.findElement(By.cssSelector(".product-overlay .add-to-cart"))), Duration.ofSeconds(6));

        actions.moveToElement(addToCartBtn).click().perform();
    }
}
