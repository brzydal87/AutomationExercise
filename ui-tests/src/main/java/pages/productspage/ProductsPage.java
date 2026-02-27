package pages.productspage;

import common.utils.ListOperationUtils;
import enums.Brands;
import enums.MainCategory;
import models.Product;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import pages.productspage.modals.AddedToChartModal;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import static common.utils.WebElementUtils.clickElement;
import static common.utils.WebElementUtils.fillFieldWithText;

public class ProductsPage extends BasePage<ProductsPage> {

    @FindBy(css = "button#submit_search")
    private WebElement searchBtn;

    @FindBy(css = "div.product-image-wrapper")
    private List<WebElement> productsList;

    @FindBy(css = "div.panel-heading a")
    private List<WebElement> categoriesList;

    @FindBy(css = "div.brands-name li")
    private List<WebElement> brandsList;

    private By productsSearchInput = By.cssSelector("#search_product");

    public ProductsPage(WebDriver driver) {
        super(driver);
        waitForProductsToLoad();
    }

    @Override
    public By pageMarker() {
        return productsSearchInput;
    }

    public ProductsPage searchesForProductByName(String productName) {
        fillFieldWithText(getElement(productsSearchInput), productName);
        clickElement(driver, searchBtn);
        return new ProductsPage(driver);
    }

    public ProductsPage userFilterProductsByCategory(Product product) {
        //selectCategory(product.getCategory());
        selectSubCategory(product);
        return new ProductsPage(driver);
    }

    public ProductsPage userFilterProductsByBrand(Product product) {
        selectBrand(product.getBrand());
        return new ProductsPage(driver);
    }

    public void addProductsToChart(List<Product> products) {
        for (Product product : products) {
            int quantity = Math.max(product.getQuantity(), 0);
            for (int i = 0; i < quantity; i++) {
                addProductByNameToChart(product);
                AddedToChartModal modal = new AddedToChartModal(driver);

                webWaitsUtils.waitForElementToBeClickable(
                        modal.continueShoppingBtn,
                        Duration.ofSeconds(5)
                );
                modal.clickContinueShopping();
            }
        }
    }



//    public void addSingle(Product product) {
//        addProductByNameToChart(product);
//
//        AddedToChartModal modal = new AddedToChartModal(driver);
//        webWaitsUtils.waitForElementToBeClickable(modal.continueShoppingByn, Duration.ofSeconds(5));
//        modal.clickContinueShopping();
//    }
//
//    public void add(Product product) {
//
//        int quantity = Math.max(product.getQuantity(), 0);
//
//        for (int i = 0; i < quantity; i++) {
//            addSingle(product);
//        }
//    }
//
//    @Step("User adds products to cart: {products.name}")
//
//    public void addProductsToChart(List<Product> products) {
//        products.forEach(this::add);
//    }

    public void waitForProductsToLoad() {
        webWaitsUtils.waitUntil(ExpectedConditions
                .numberOfElementsToBeMoreThan(By.cssSelector("div.product-image-wrapper"), 0), Duration.ofSeconds(5));
    }

    public List<ProductCard> getProducts() {
        return productsList.stream()
                .map(e -> new ProductCard(driver, e))
                .toList();
    }

    private void addProductByNameToChart(Product product) {
        getProducts().stream()
                .filter(productCard -> productCard.getName().contains(product.getName()))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Product was not found: " + product.getName()))
                .addToCart();
    }

    private WebElement selectCategory(MainCategory categories) {
        WebElement category = ListOperationUtils
                .selectFirstMatching(categoriesList, el -> el.getText().equalsIgnoreCase(categories.getDisplayName().toUpperCase()),
                "Category: '%s' not found".formatted(categories.getDisplayName()));

        return webWaitsUtils.waitForElementToBeClickable(category, Duration.ofSeconds(3));
    }

    private void selectSubCategory(Product product) {
        WebElement category = selectCategory(product.getCategory());
        category.click();

        String mainCatText = product.getCategory().getDisplayName();

        webWaitsUtils.waitForCondition(
                d -> !driver.findElements(By.xpath(
                                "//div[@id='accordian']//a[normalize-space()='" + mainCatText + "']" +
                                        "/ancestor::div[@class='panel panel-default']//div[contains(@class, 'panel-body')]"))
                        .isEmpty(), Duration.ofSeconds(6), "Panel body for: " + mainCatText + " did not appear");

        String subText = product.getSubCategory().getDisplayName().trim();

        By subLocator = By.xpath(
                "//div[@id='accordian']//div[contains(@class, 'panel-body')]" +
                        "//a[normalize-space(text()) = '" + subText + "']"
        );

        WebElement subLink = webWaitsUtils.waitForElementToBeClickable(subLocator, Duration.ofSeconds(5));
        subLink.click();
    }

    private void selectBrand(Brands brands) {
        WebElement brand = ListOperationUtils
                .selectFirstMatching(brandsList, el -> el.getText().contains(brands.brandName.toUpperCase()),
                "Brand: '%s' not found: ".formatted(brands.brandName));

        webWaitsUtils.waitForElementToBeClickable(brand, Duration.ofSeconds(3)).click();
    }
}
