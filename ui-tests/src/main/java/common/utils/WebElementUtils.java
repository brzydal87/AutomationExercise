package common.utils;

import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static pages.BasePage.clearOverlays;

public final class WebElementUtils {

    private final WebDriver driver;
    private static int RETRIES = 3; //TODO move to config?

    public WebElementUtils(WebDriver driver) {
        this.driver = driver;
    }

    public static void click (WebDriver driver, WebElement webElement) {
        clearOverlays(driver);
        webElement.click();
    }

    public static void clickElement (WebElement webElement) {
        webElement.click();
    }

    public static void clickElement(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); //TODO add global timeout to config
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );

        JavaScriptUtils.scrollIntoView(driver, element);

        for (int i = 0; i <= RETRIES; i++) {

            try {
                click(driver, element);
                return;
            }
            catch (StaleElementReferenceException e) {
                element = driver.findElement(locator);
            }
            catch (ElementClickInterceptedException e) {
                if (i == RETRIES) break;
            }
        }

        // Actions fallback
        try {
            new Actions(driver)
                    .moveToElement(element)
                    .click()
                    .perform();
            return;
        } catch (Exception ignored) {}

        // LAST RESORT
        JavaScriptUtils.jsClick(driver, element);
    }

    public static void clickElement(WebDriver driver, WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(8));

        wait.until(ExpectedConditions.visibilityOf(element));

        JavaScriptUtils.scrollIntoView(driver, element);

        for (int i = 0; i < 2; i++) {
            try {
                element.click();
                return;
            }
            catch (StaleElementReferenceException e) {
                throw new RuntimeException(
                        "Element became stale — use By-based click instead", e);
            }
            catch (ElementClickInterceptedException ignored) {}
        }

        // Actions fallback
        try {
            new Actions(driver)
                    .moveToElement(element)
                    .click()
                    .perform();
            return;
        }
        catch (Exception ignored) {}

        // Last resort
        JavaScriptUtils.jsClick(driver, element);
    }

    public static String getText(WebElement webElement) {
        return getText(webElement, false, null);
    }

    public static String getText(WebElement webElement, boolean returnIfAbsent, String returnValue) {
        try {
            String text = webElement.getText();
            return (StringUtils.isBlank(text) && returnIfAbsent) ? returnValue : text;
        } catch (NoSuchElementException e) {
            if (returnIfAbsent) {
                return returnValue;
            }
            throw e;
        }
    }

    public static boolean isDisplayed(WebElement webElement) {
        //log.info("");
        try {
            boolean isDisplayed = webElement.isDisplayed();
            //log.info("WebElement is " + (isDisplayed ? "displayed" : "not displayed"));
            return isDisplayed;
        } catch (NotFoundException | StaleElementReferenceException | ElementNotInteractableException e) {
            //log.info("WebElement is not present in the DOM");
            return false;
        }
    }

    public static void fillFieldWithText(WebElement webElement, String text) {
        webElement.clear();
        webElement.sendKeys(text);
    }

    public void click(By locator) {
        WebElement element =
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.elementToBeClickable(locator));

        element.click();
    }

    public static void jsClick(WebDriver driver, WebElement webElement) {
        JavaScriptUtils.jsClick(driver, webElement);
    }

    public static void scrollToElement(WebDriver driver, WebElement webElement) {
        JavaScriptUtils.scrollIntoView(driver, webElement);
    }

    private static ExpectedCondition<Boolean> tryToClick(WebElement webElement) {
        return new ExpectedCondition<>() {
            public Boolean apply(WebDriver driver) {
                try {
                    click(driver, webElement);
                } catch (StaleElementReferenceException e) {
                    return false;
                }
                return true;
            }
            public String toString() {
                return "Wait for element to be clicked";
            }
        };
    }
}