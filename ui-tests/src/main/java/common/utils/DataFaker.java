package common.utils;

import com.github.javafaker.Faker;
import lombok.Getter;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DataFaker {

    @Getter
    private static final String SUFFIX = "UI-TEST";
    private static final int MINIMAL_Value = 1;
    private static final int MAX_VALUE = 100000000;
    private static final Faker FAKER = new Faker();

    //TODO refactor below
    //private static final Instant TIMESTAMP = Instant.now(Clock.systemDefaultZone());
    static LocalTime now = LocalTime.now();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    static String formattedTime = now.format(formatter);

    public static String getName() {
        return FAKER.name().firstName() + formattedTime + SUFFIX;
    }

    public static String getLastName() {
        return FAKER.name().lastName()  + " " + SUFFIX;
    }

    public static String getEmail() {
        return FAKER.name().lastName() + "@gmail.com";
    }

    public static String getNumberBetween (int MINIMAL_Value, int MAX_VALUE) {
        return String.valueOf(FAKER.number().numberBetween(MINIMAL_Value, MAX_VALUE));
    }

    public static int getRandomNumber (int min, int max) {
        return FAKER.number().numberBetween(min, max);
    }

    public static String getRandomString (int letters) {
        return FAKER.lorem().characters(letters);
    }

    public static String getRandomPhoneNumber () {
        return FAKER.phoneNumber().cellPhone();
    }

    public static String getRandomStreet () {
        return FAKER.address().streetAddress();
    }

    public static String getRandomCity () {
        return FAKER.address().city();
    }

    public static String getRandomZipCode () {
        return FAKER.address().zipCode();
    }
}