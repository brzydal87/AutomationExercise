package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@AllArgsConstructor
@Getter
public enum MainCategory {
    MEN     ("Men",     "men"),
    WOMEN   ("Women",   "women"),
    KIDS    ("Kids",    "kids");

    private final String displayName;
    private final String urlSlug;

    public static MainCategory fromDisplayName(String text) {
        return Arrays.stream(values())
                .filter(v -> v.displayName.equalsIgnoreCase(text.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Unknown MainCategory: " + text));
    }
}