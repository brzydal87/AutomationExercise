package common.utils.webdriver.browsers;

import org.openqa.selenium.MutableCapabilities;

public interface BrowserOptionsProvider {

    MutableCapabilities getOptions();
}
