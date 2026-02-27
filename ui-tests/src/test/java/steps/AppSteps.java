package steps;

import org.openqa.selenium.WebDriver;

public class AppSteps {

    private final WebDriver driver;
    public final SignInLogInSteps signInLogInSteps;
    public final CheckoutSteps checkoutSteps;
    public final ProductsSteps productsSteps;
    public final CommonSteps commonSteps;


    public AppSteps(WebDriver driver) {
        this.driver = driver;
        this.signInLogInSteps = new SignInLogInSteps(driver);
        this.checkoutSteps = new CheckoutSteps(driver);
        this.productsSteps = new ProductsSteps(driver);
        this.commonSteps = new CommonSteps(driver);
    }
}
