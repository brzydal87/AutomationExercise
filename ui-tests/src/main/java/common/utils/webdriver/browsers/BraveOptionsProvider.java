package common.utils.webdriver.browsers;

import common.configuration.Config;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;

public class BraveOptionsProvider implements BrowserOptionsProvider {

    @Override
    public MutableCapabilities getOptions() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

        if (Config.headless()) {
            options.addArguments("--headless=new");
        }

        return options;
    }
}