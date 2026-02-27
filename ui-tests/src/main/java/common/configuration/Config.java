package common.configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {

    private static final Properties props = new Properties();

    static {
        try (InputStream is =
                     Config.class.getClassLoader()
                             .getResourceAsStream("configuration.properties")) {

            props.load(is);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String siteUrl() {
        return System.getProperty("siteurl",
                props.getProperty("siteurl", "https://automationexercise.com"));
    }

    public static String browser() {
        return System.getProperty("browser",
                props.getProperty("browser", "chrome"));
    }

    public static boolean remote() {
        return Boolean.parseBoolean(
                System.getProperty("remote",
                        props.getProperty("remote", "false")));
    }

    public static String remoteUrl() {
        return props.getProperty("remoteUrl");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(
                System.getProperty("headless",
                        props.getProperty("headless", "false")));
    }

    public static boolean reuseDriver() {
        return Boolean.parseBoolean(
                System.getProperty("reusewebdriver",
                        props.getProperty("reusewebdriver", "false")));
    }
}