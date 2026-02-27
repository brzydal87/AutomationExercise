package pages;

import common.utils.WebWaitsUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BaseComponent {

    protected final WebDriver driver;
    protected final WebElement root;
    protected final WebWaitsUtils waits;

    protected BaseComponent(WebDriver driver, WebElement root) {
        this.driver = driver;
        this.root = root;
        this.waits = new WebWaitsUtils(driver);
    }
}