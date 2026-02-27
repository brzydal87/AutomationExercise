package pages.checkout.shoppingcarttable;

import enums.MainCategory;
import enums.SubCategory;
import models.ProductShoppingCart;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BaseComponent;

public class ShoppingCartProductRow extends BaseComponent {

    @FindBy(css = "td.cart_total p")
    private WebElement productTotalPrice;

    @FindBy(css = "td.cart_delete a")
    private WebElement productRemoveBtn;

    public ShoppingCartProductRow(WebDriver driver, WebElement root) {
        super(driver, root);
    }

    public ProductShoppingCart getCartRow() {
        return ProductShoppingCart.builder()
                .name(getName())
                .price(getPrice())
                //.quantity(getQuantity())
                .category(MainCategory.fromDisplayName(getCategoryAndSubcategory()[0]))
                .subCategory(SubCategory.fromDisplayName(getCategoryAndSubcategory()[1]))
                // Total price
                .build();
    }

    public String getName() {
        return root.findElement(By.cssSelector("td.cart_description a")).getText();
    }

    private String [] getCategoryAndSubcategory() {
        return root.findElement(By.cssSelector("td.cart_description p")).getText().split("\\s*>\\s*");
    }

    private int getPrice() {
        return Integer.parseInt(root.findElement(By.cssSelector("td.cart_price p")).getText().replaceAll("[^\\d]", ""));
    }

    private int getQuantity() {
        return Integer.parseInt(root.findElement(By.cssSelector("td.cart_quantity button")).getText());
    }

    private int getTotalPRice() {
        return Integer.parseInt(root.findElement(By.cssSelector("p.cart_total_price p")).getText().replaceAll("[^\\d]", ""));
    }

    public void removeFromBasket() {
        root.findElement(By.cssSelector("td.cart_delete a")).click();
    }
}
