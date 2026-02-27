package common.utils.webdriver.driverfactory;

import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;

public class SeleniumExtension
        implements BeforeEachCallback, AfterEachCallback {

    @Override
    public void beforeEach(ExtensionContext context) {

        WebDriver driver = WebDriverFactory.createDriver();
        DriverManager.setDriver(driver);
    }

    @Override
    public void afterEach(ExtensionContext context) {

        DriverManager.quitDriver();
    }
}