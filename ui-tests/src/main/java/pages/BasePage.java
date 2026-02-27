package pages;

import common.utils.JavaScriptUtils;
import common.utils.WebElementUtils;
import common.utils.WebWaitsUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.common.NavigationBar;

import java.time.Duration;
import java.util.List;
import java.util.function.Consumer;

public abstract class BasePage<T extends BasePage<T>> {

    protected WebDriver driver;
    protected WebWaitsUtils webWaitsUtils;
    protected WebElementUtils webelementUtils;
    public abstract By pageMarker(); //should it be public needed for nav
    protected NavigationBar nav;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.nav = new NavigationBar(driver);
        webWaitsUtils = new WebWaitsUtils(driver);
        webelementUtils = new WebElementUtils(driver);
        PageFactory.initElements(driver, this);

        waitForPageLoad(); //TODO add timeout as a parameter
    }

//    @SuppressWarnings("unchecked")
//    protected T get() {
//        return (T) this;
//    }

    @SuppressWarnings("unchecked")
    protected T self() {
        return (T) this;
    }

    public T meanwhile(Consumer<T> consumer) {
        consumer.accept(self());
        return self();
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public WebElement getElement(By locator) {
        return driver.findElement(locator);
    }

//    protected void scrollIntoView(WebElement e) {
//        ((JavascriptExecutor)driver)
//                .executeScript("arguments[0].scrollIntoView({block:'center'});", e);
//    }

    protected void waitForDomReady() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d ->
                        ((JavascriptExecutor)d)
                                .executeScript("return document.readyState")
                                .equals("complete"));
    }

    public void acceptCookiesIfPresent() {
        By acceptCookiesBtn = By.xpath("//button[@class='fc-button fc-cta-consent fc-primary-button']");
        try {
            webWaitsUtils.waitForElementToBeClickable(acceptCookiesBtn, Duration.ofSeconds(5)).click();
        } catch (TimeoutException e) {

        }
    }

    public void safeClick(WebElement el) {
        for (int i = 0; i < 3; i++) {
            try {
                el.click();
                return;
            } catch (ElementClickInterceptedException e) {
                removeAdOverlays(driver);
            }
        }
        throw new RuntimeException("Click intercepted after retries");
    }

    public static void removeAdOverlays(WebDriver driver) {
        JavaScriptUtils.removeAdds(driver);
    }

    public static void clearOverlays(WebDriver driver) {

        List<By> killers = List.of(
                By.cssSelector("[id*='ad_position_box']")
                //By.cssSelector("[class*='ad']"),
                //By.cssSelector("iframe"),
                //By.cssSelector("[class*='overlay']"),
                //By.cssSelector("[class*='popup']")
        );

        for (By k : killers) {
            driver.findElements(k).forEach(el -> {
                try {
                    ((JavascriptExecutor) driver)
                            .executeScript("arguments[0].remove()", el);
                } catch (Exception ignored) {}
            });
        }
    }

    private void waitForPageLoad() {
        removeAdOverlays(driver);
        waitForDomReady();
    }
}