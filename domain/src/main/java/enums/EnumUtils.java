package enums;

import java.util.Arrays;
import java.util.function.Function;

public class EnumUtils {

    public static <E extends Enum<E>> E fromText(
            Class<E> enumClass,
            String text,
            Function<E, String> extractor
    ) {
        String normalized = text.trim();

        return Arrays.stream(enumClass.getEnumConstants())
                .filter(e -> extractor.apply(e).equalsIgnoreCase(normalized))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unknown value '" + text + "' for enum " + enumClass.getSimpleName()));
    }
}
