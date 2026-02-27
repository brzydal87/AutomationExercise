package common.utils.webdriver.driverfactory;

import common.configuration.Config;
import common.utils.webdriver.browsers.BrowserOptionsProvider;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class WebDriverFactory {

    public static WebDriver createDriver() {

        BrowserOptionsProvider provider =
                BrowserOptionsResolver.resolve(Config.browser());

        if (Config.remote()) {

            try {
                return new RemoteWebDriver(
                        new URL(Config.remoteUrl()),
                        provider.getOptions()
                );
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        }

        return createLocal(provider.getOptions());
    }

    private static WebDriver createLocal(
            MutableCapabilities options) {

        if (options instanceof ChromeOptions)
            return new ChromeDriver((ChromeOptions) options);

//        if (options instanceof FirefoxOptions)
//            return new FirefoxDriver((FirefoxOptions) options);

        throw new IllegalArgumentException("Unsupported browser");
    }
}
