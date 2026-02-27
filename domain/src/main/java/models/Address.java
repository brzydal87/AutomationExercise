package models;

import lombok.*;

import java.util.Random;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    String address;
    String address2;
    Country country;
    String state;
    String city;
    String zipCode;

    @AllArgsConstructor
    public enum Country {
        INDIA("India"),
        USA("United States");

        private final String countryName;
        private static final Random RANDOM = new Random();
        private static final Country[] VALUES = values();

        public static Country random() {
            return VALUES[RANDOM.nextInt(VALUES.length)];
        }

        public String getCountryName() {
            return countryName;
        }
    }
}


