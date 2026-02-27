package pages.checkout;

import models.Address;
import models.Customer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;

import java.util.Arrays;

public class CheckoutPage extends BasePage<ShoppingCartPage> {

    private By placeOrder = By.cssSelector("a.check_out"); //The same locator as for shopping cart page

    @FindBy(css = "#address_delivery > li.address_firstname")
    private WebElement customerName;

    @FindBy(xpath = "//ul[@id='address_delivery']//li[contains(@class,'address_address1')][1]")
    private WebElement companyName;

    @FindBy(xpath = "//ul[@id='address_delivery']//li[contains(@class,'address_address1')][2]")
    private WebElement address;

    @FindBy(xpath = "//ul[@id='address_delivery']//li[contains(@class,'address_city address_state_name address_postcode')]")
    private WebElement cityStatePostCode;

    @FindBy(xpath = "//ul[@id='address_delivery']//li[contains(@class,'address_country_name')]")
    private WebElement countryName;

    @FindBy(xpath = "//ul[@id='address_delivery']//li[contains(@class,'address_phone')]")
    private WebElement phoneNumber;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public Customer getCustomerData() {
        String customerFullName = customerName.getText().trim();
        String[] nameParts = customerFullName.split("\\s+", 2);

        String cityStateZipCode = cityStatePostCode.getText().trim();
        String[] addressParts = cityStateZipCode.split("\\s+");
        String zip = addressParts[addressParts.length - 1];
        String state = addressParts[addressParts.length - 2];
        String city = String.join(" ",
                Arrays.copyOf(addressParts, addressParts.length - 2));

        return Customer.builder()
                .firstName(nameParts[0])
                .lastName(nameParts.length > 1 ? nameParts[1] : "" )
                .company(companyName.getText())
                .address(Address.builder()
                        .city(city)
                        .state(state)
                        .zipCode(zip)
                        .country(countryName.getText().equals("India") ? Address.Country.INDIA : Address.Country.USA)
                        .build())
                .build();
    }

    @Override
    public By pageMarker() {
        return placeOrder;
    }
}

