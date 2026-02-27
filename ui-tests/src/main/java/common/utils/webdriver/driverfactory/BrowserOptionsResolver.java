package common.utils.webdriver.driverfactory;

import common.utils.webdriver.browsers.BraveOptionsProvider;
import common.utils.webdriver.browsers.BrowserOptionsProvider;
import common.utils.webdriver.browsers.ChromeOptionsProvider;

public class BrowserOptionsResolver {

    public static BrowserOptionsProvider resolve(String browser) {

        switch (browser.toLowerCase()) {

            case "chrome":
                return new ChromeOptionsProvider();

            case "brave":
                return new BraveOptionsProvider();

//            case "firefox":
//                return new FirefoxOptionsProvider();

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }
    }
}