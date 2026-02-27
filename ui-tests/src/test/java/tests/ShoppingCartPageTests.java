package tests;

import common.mappers.CartItemMapper;
import common.utils.AssertionUtils;
import common.utils.providers.DataProvider;
import constants.ProductNames;
import enums.MainCategory;
import enums.SubCategory;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import models.Customer;
import models.Product;
import models.ProductShoppingCart;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(BaseTest.TestWatcher.class)
public class ShoppingCartPageTests extends BaseTest {

    Product product = DataProvider.getProduct();
    Product product2 = DataProvider.getProduct();
    Customer customer = DataProvider.getCustomer();

    @Test
    @Epic("Shopping cart")
    @Feature("Verify shopping cart")
    @Story("User can add and verify products in shopping cat")
    //@DisplayName("[TC] ")
    public void shoppingCartTest() {
        product2.setName(ProductNames.Dress);
        product2.setCategory(MainCategory.WOMEN);
        product2.setSubCategory(SubCategory.DRESS);
        product2.setPrice(1000);
        product2.setQuantity(3);
        List<Product> products = List.of(product, product2);

        List<ProductShoppingCart> basketProducts = new ArrayList<>();
        basketProducts.add(CartItemMapper.fromProduct(product));
        basketProducts.add(CartItemMapper.fromProduct(product2));

        appSteps.commonSteps
                .navigateToSignInPage();
        appSteps.signInLogInSteps
                .performLogIn(customer);
        appSteps.commonSteps
                .navigateToProductsPage();
        appSteps.productsSteps
                .addProducts(products);
        appSteps.commonSteps
                .navigateToShoppingChartPage()
                .meanwhile(shoppingCartPage -> {
                    AssertionUtils.verifyListSizeEqual(shoppingCartPage.getAddedProductsListSize(), products.size());
                    AssertionUtils.assertModelsEqual("Verify added products", shoppingCartPage.getProductsTableData(), products,
                            "availability", "brand");

                    shoppingCartPage.removeProductFromBasketByName(basketProducts);

                    Assertions.assertEquals(0, shoppingCartPage.getAddedProductsListSize());
                });
    }
}
