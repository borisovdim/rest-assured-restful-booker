package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AppConfig {
    private static final Properties props = new Properties();
    private static final String profile = getProfileFromSystemProperty();

    static {
        loadProperties();
    }

    private static String getProfileFromSystemProperty() {
        String profile = System.getProperty("profile", "local");
        String envProfile = System.getenv("PROFILE");
        return envProfile != null ? envProfile : profile;
    }

    private static void loadProperties() {
        try (InputStream input = AppConfig.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input == null) {
                throw new RuntimeException("application.properties not found");
            }
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load application.properties", e);
        }
    }

    public static String getBaseUrl() {
        return props.getProperty(profile + ".BASE_URL");
    }

    public static String getUser() {
        return props.getProperty(profile + ".USER");
    }

    public static String getPassword() {
        return props.getProperty(profile + ".PASS");
    }

    public static String getProfile() {
        return profile;
    }
}
