package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class PropertyReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = PropertyReader.class.getResourceAsStream("/config.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException(
                        "Не найден config.properties — положите файл в src/test/resources/");
            }
            PROPERTIES.load(inputStream);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private PropertyReader() {
    }

    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }

    public static String getRequired(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("В config.properties задайте непустое значение для ключа: " + key);
        }
        return value.trim();
    }
}
