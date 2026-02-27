package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

@AllArgsConstructor
@Getter
public enum SubCategory {
    JEANS       ("Jeans",       "jeans"),
    TSHIRTS     ("Tshirts",    "t-shirts"),
    DRESS     ("Dress",     "dress"),
    TOPS     ("Tops",     "tops"),
    BLOUSES     ("Blouses",     "blouses"),
    SKIRTS      ("Skirts",      "skirts"),
    SHOES       ("Shoes",       "shoes"),
    TOYS        ("Toys",        "toys");

    private final String displayName;
    private final String urlSlug;

    public static SubCategory fromDisplayName(String text) {
        String n = normalize(text);

        return Arrays.stream(values())
                .filter(v -> normalize(v.displayName).equals(n))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Unknown SubCategory: " + text));
    }

    private static String normalize(String s) {
        return s.trim().toLowerCase();
    }
}