package com.akashdebnath.ui.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Optional;
import java.util.Properties;

/** config.properties, with any key overridable from the command line: {@code -Dbrowser=firefox}. */
public final class Config {

    private static final Properties PROPERTIES = load();

    private Config() {
    }

    public static String baseUrl() {
        return required("base.url").replaceAll("/+$", "");
    }

    public static Browser browser() {
        return Browser.valueOf(required("browser").toUpperCase());
    }

    public static boolean headless() {
        return Boolean.parseBoolean(required("headless"));
    }

    public static Optional<String> gridUrl() {
        return optional("grid.url");
    }

    public static Optional<String> browserBinary() {
        return optional("browser.binary");
    }

    public static Duration timeout() {
        return Duration.ofSeconds(Long.parseLong(required("timeout.seconds")));
    }

    private static String required(String key) {
        return optional(key).orElseThrow(() -> new IllegalStateException("Missing setting: " + key));
    }

    private static Optional<String> optional(String key) {
        String value = System.getProperty(key, PROPERTIES.getProperty(key));
        return value == null || value.isBlank() ? Optional.empty() : Optional.of(value.trim());
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties not found on the classpath");
            }
            properties.load(in);
            return properties;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
