package common.utils;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Random;
import java.util.function.Predicate;

public class ListOperationUtils {

    private static final Random random = new Random();

    public ListOperationUtils(WebElement selectElement) {
        if (selectElement == null) {
            throw new IllegalArgumentException("WebElement nie może być null");
        }
    }

    public static WebElement selectFirstMatching(
            List<WebElement> elements,
            Predicate<WebElement> matcher,
            String notFoundMessage
    ) {
        return elements.stream()
                .filter(matcher)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(notFoundMessage));
    }
}
