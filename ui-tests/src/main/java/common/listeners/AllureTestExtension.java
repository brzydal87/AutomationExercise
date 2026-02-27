package common.listeners;

import common.utils.webdriver.driverfactory.DriverManager;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class AllureTestExtension implements TestWatcher {

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        WebDriver driver = DriverManager.getDriver();

        if (driver != null) {
            attachScreenshot(driver);
            attachPageSource(driver);
        }
    }

    private void attachScreenshot(WebDriver driver) {
        byte[] screenshot =
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

        Allure.getLifecycle().addAttachment(
                "Screenshot",
                "image/png",
                "png",
                screenshot
        );
    }

    private void attachPageSource(WebDriver driver) {
        Allure.addAttachment(
                "Page Source",
                "text/html",
                driver.getPageSource(),
                ".html"
        );
    }
}