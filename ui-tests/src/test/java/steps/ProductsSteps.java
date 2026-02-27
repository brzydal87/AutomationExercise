package steps;

import io.qameta.allure.Step;
import models.Product;
import org.openqa.selenium.WebDriver;
import pages.productspage.ProductsPage;

import java.util.List;

public class ProductsSteps extends BaseSteps{

    public ProductsSteps(WebDriver driver) {
        super(driver);
    }

    @Step("User adds products {products.name} to the shopping cart")
    public ProductsPage addProducts(List<Product> products) {
        new ProductsPage(driver).addProductsToChart(products);
        return new ProductsPage(driver);
    }
}
