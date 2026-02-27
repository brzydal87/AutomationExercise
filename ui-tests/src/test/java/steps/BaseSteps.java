package steps;

import common.utils.WebElementUtils;
import common.utils.WebWaitsUtils;
import org.openqa.selenium.WebDriver;

public abstract class BaseSteps {

    protected final WebDriver driver;
    protected final WebWaitsUtils waitUtils;
    protected final WebElementUtils elementUtils;

    public BaseSteps(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WebWaitsUtils(driver);
        this.elementUtils = new WebElementUtils(driver);
    }
}
