package assigment.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE = "config.properties";

    static {
        properties = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new RuntimeException("Unable to find " + CONFIG_FILE);
            }
            properties.load(input);
        } catch (IOException ex) {
            throw new RuntimeException("Error loading configuration file", ex);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getUsername() {
        return getProperty("test.username");
    }

    public static String getPassword() {
        return getProperty("test.password");
    }

    public static String getAppiumServerUrl() {
        return getProperty("appium.server.url");
    }

    public static String getDeviceName() {
        return getProperty("device.name");
    }

    public static String getAppPath() {
        return getProperty("app.path");
    }

    public static String getAppActivity() {
        return getProperty("app.activity");
    }

    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }

    public static int getAdbExecTimeout() {
        return Integer.parseInt(getProperty("adb.exec.timeout"));
    }

    public static int getNewCommandTimeout() {
        return Integer.parseInt(getProperty("new.command.timeout"));
    }

    public static int getAppWaitDuration() {
        return Integer.parseInt(getProperty("app.wait.duration"));
    }
}
