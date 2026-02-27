package steps;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import pages.checkout.ShoppingCartPage;
import pages.common.NavigationBar;
import pages.loginpage.SignInLoginPage;
import pages.productspage.ProductsPage;

public class CommonSteps extends BaseSteps {

    protected NavigationBar navigationBar;

    public CommonSteps(WebDriver driver) {
        super(driver);
        navigationBar = new NavigationBar(driver);
    }

    @Step("User navigates to Shopping Cart Page ")
    public ShoppingCartPage navigateToShoppingChartPage() {
        return navigationBar.navigateToPage(NavigationBar.NavigationPageLinks.CHART);
    }

    @Step("User navigates to Products Page")
    public ProductsPage navigateToProductsPage() {
        return navigationBar.navigateToPage(NavigationBar.NavigationPageLinks.PRODUCTS);
    }

    @Step("User navigates to Sign in Page")
    public SignInLoginPage navigateToSignInPage() {
            return navigationBar.navigateToPage(NavigationBar.NavigationPageLinks.SIGNIN);
    }
}