package common.utils;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class SelectUtils {

    private final Select select;
    private final WebElement selectElement;
    private static final Random random = new Random();

    public SelectUtils(WebElement selectElement) {
        if (selectElement == null) {
            throw new IllegalArgumentException("WebElement nie może być null");
        }
        this.selectElement = selectElement;
        this.select = new Select(selectElement);
    }

    public void selectByVisibleText(String visibleText) {
        try {
            select.selectByVisibleText(visibleText);
        } catch (NoSuchElementException e) {
            throw new NoSuchElementException(
                    "Nie znaleziono opcji o tekście: '" + visibleText + "' w select: " + getSelectInfo());
        }
    }

    public void selectByValue(String value) {
        try {
            select.selectByValue(value);
        } catch (NoSuchElementException e) {
            throw new NoSuchElementException(
                    "Nie znaleziono opcji o value='" + value + "' w select: " + getSelectInfo());
        }
    }

    public void selectByIndex(int index) {
        if (index < 0 || index >= getOptionsCount()) {
            throw new IllegalArgumentException(
                    "Indeks " + index + " jest poza zakresem. Dostępne opcje: 0.." + (getOptionsCount() - 1));
        }
        select.selectByIndex(index);
    }

    public String selectRandomOption() {
        List<WebElement> options = select.getOptions();
        if (options.isEmpty()) {
            throw new IllegalStateException("Select nie zawiera żadnych opcji: " + getSelectInfo());
        }

        // Losujemy indeks (0-based)
        int randomIndex = random.nextInt(options.size());
        WebElement chosen = options.get(randomIndex);

        // Jeśli opcja jest wyłączona – próbujemy jeszcze raz (max 5 prób)
        int attempts = 0;
        while (chosen.isEnabled() == false && attempts < 5) {
            randomIndex = random.nextInt(options.size());
            chosen = options.get(randomIndex);
            attempts++;
        }

        String text = chosen.getText().trim();
        select.selectByIndex(randomIndex);

        return text;
    }

    public String getFirstSelectedOptionText() {
        return select.getFirstSelectedOption().getText().trim();
    }

    public List<String> getAllOptionsText() {
        return select.getOptions().stream()
                .map(WebElement::getText)
                .map(String::trim)
                .collect(Collectors.toList());
    }

    public int getOptionsCount() {
        return select.getOptions().size();
    }

    public boolean isMultiple() {
        return select.isMultiple();
    }

    public void deselectAll() {
        if (!isMultiple()) {
            throw new UnsupportedOperationException("deselectAll działa tylko na select[multiple]");
        }
        select.deselectAll();
    }

    // Pomocnicza metoda – ładniejszy komunikat o błędzie
    private String getSelectInfo() {
        String id = selectElement.getAttribute("id");
        String name = selectElement.getAttribute("name");
        String locatorInfo = (id != null && !id.isEmpty()) ? "id=" + id :
                (name != null && !name.isEmpty()) ? "name=" + name : "bez id/name";

        return locatorInfo + " (" + selectElement.getTagName() + ")";
    }
}