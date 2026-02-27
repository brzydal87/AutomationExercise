package common.utils.webdriver.browsers;

import common.configuration.Config;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChromeOptionsProvider implements BrowserOptionsProvider {

    @Override
    public MutableCapabilities getOptions() {

        ChromeOptions options = new ChromeOptions();

        options.addExtensions(new File("src//main//resources//uBlock.crx"));
        options.addExtensions(new File("src//main//resources//addblock.crx"));
        //options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        options.setExperimentalOption("excludeSwitches", List.of("enable-automation"));
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        options.setExperimentalOption("prefs", prefs);

        if (Config.headless()) {
            options.addArguments("--headless=new");
        }

        return options;
    }
}