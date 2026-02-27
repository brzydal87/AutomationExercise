package tests;

import common.utils.AssertionUtils;
import common.utils.providers.DataProvider;
import io.qameta.allure.Step;
import models.Customer;
import models.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.checkout.CheckoutPage;

import java.util.List;

import static constants.ProductNames.Dress;

@ExtendWith(BaseTest.TestWatcher.class)
public class CheckoutPageTests extends BaseTest {

    Customer customer = DataProvider.getCustomer();
    Product product = DataProvider.getProduct();
    Product product2 = DataProvider.getProduct();
    CheckoutPage checkoutPage;

    @Test
    @Step("Verify User is able to complete checkout")
    @DisplayName("[TC] ")
    public void checkoutFlowTest() {
        product2.setName(Dress);
        List<Product> products = List.of(product, product2);

        appSteps.commonSteps
                .navigateToSignInPage();
        appSteps.signInLogInSteps
                .performLogIn(customer);
        appSteps.productsSteps
                .addProducts(products);
        appSteps.commonSteps
                .navigateToShoppingChartPage()
                .meanwhile(shoppingCartPage -> {
                    AssertionUtils.verifyListSizeEqual(shoppingCartPage.getAddedProductsListSize(), products.size());

                    checkoutPage = shoppingCartPage.clickProceedCheckoutBtn();

                    AssertionUtils.assertModelsEqual("Checking customer models", customer, checkoutPage.getCustomerData(),
                                "address.country");
                });
    }
}