package common.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class JavaScriptUtils {

        private static String DocumentCompletedScript = "return document.readyState == 'complete'";
        //private static String ScrollIntoViewScript = "arguments[0].scrollIntoView({block:'center'});"; //TODO verify which one works
        //private static String ScrollIntoView = "arguments[0].scrollIntoView({block:'center'});";
        private static String scroll = "arguments[0].scrollIntoView({block:'center',inline:'nearest'});";
        private static String clickScript = "arguments[0].click();";

        private JavaScriptUtils() {}

        public static void scrollIntoView(WebDriver driver, WebElement element) {
            ((JavascriptExecutor) driver)
                    .executeScript(scroll, element);
        }

        public static void jsClick(WebDriver driver, WebElement element) {
            ((JavascriptExecutor) driver)
                    .executeScript(clickScript, element);
        }

        public static void removeAdds(WebDriver driver) {
            ((JavascriptExecutor)driver)
                    .executeScript("const elements = document.getElementsByClassName('adsbygoogle adsbygoogle-noablate'); w" +
                            "hile (elements.length > 0) elements[0].remove()");
        }
}
