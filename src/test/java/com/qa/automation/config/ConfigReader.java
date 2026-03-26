package com.qa.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    static {
        properties = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getWeatherBaseUrl() {
        return getProperty("weather.api.base.url");
    }

    public static String getJsonPlaceholderBaseUrl() {
        return getProperty("jsonplaceholder.api.base.url");
    }

    public static String getRandomUserBaseUrl() {
        return getProperty("randomuser.api.base.url");
    }
}
