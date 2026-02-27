package common.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class WebWaitsUtils {

    private static final Logger log = LoggerFactory.getLogger(WebWaitsUtils.class);
    private final WebDriver driver;

    public WebWaitsUtils(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement waitForElementToBeVisible(WebElement webElement) {
        return waitForElementToBeVisible(webElement, Duration.ofSeconds(30));
    }

    public boolean waitUntilVisible(By locator, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public WebElement waitUntilVisible(By locator, Duration timeout) {
        return buildWait(timeout)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitUntilVisible(WebElement element, Duration timeout) {
        return buildWait(timeout)
                .until(ExpectedConditions.visibilityOf(element));
    }

    public boolean waitUntilNotVisible(WebElement element, Duration timeout) {
        return buildWait(timeout)
                .until(ExpectedConditions.invisibilityOf(element));
    }

    public WebElement waitForElementToBeVisible(WebElement webElement, Duration timeout) {
        return new WebDriverWait(driver, timeout)
                .ignoring(NoSuchWindowException.class)
                .until(CustomExpectedConditions.visibilityOf(webElement));
    }

    public WebElement waitForElementToBeClickable(WebElement webElement, Duration timeout){
        log.info("Waiting for WebElement to be clickable within {} seconds.", timeout.getSeconds());
        return new WebDriverWait(driver, timeout)
                .ignoring(NoSuchElementException.class)
                .until(ExpectedConditions.elementToBeClickable(webElement));
    }

    public WebElement waitForElementToBeClickable(By webElement, Duration timeout){
        log.info("Waiting for WebElement to be clickable within {} seconds.", timeout.getSeconds());
        return new WebDriverWait(driver, timeout)
                .ignoring(NoSuchElementException.class)
                .until(ExpectedConditions.elementToBeClickable(webElement));
    }

    public <T> T waitForCondition(ExpectedCondition<T> condition, Duration timeout, String timeoutMessage) {
        WebDriverWait wait = new WebDriverWait(driver, timeout);
        if (timeoutMessage != null && !timeoutMessage.isEmpty()) {
            wait.withMessage(timeoutMessage);
        }
        return wait.until(condition);
    }
    private WebDriverWait buildWait(Duration timeout) {
        return new WebDriverWait(driver, timeout);
    }

    public <T> T waitUntil (ExpectedCondition<T> expactedCondition, Duration timeout) {
        log.info("Wait for expected condition '{}' within '{}' seconds.", timeout.getSeconds());
        return new WebDriverWait(driver, timeout).until(expactedCondition);
    }
}