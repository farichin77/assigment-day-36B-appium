package assigment.core;

import assigment.core.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    private static final ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();

    public static void initDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(ConfigReader.getDeviceName())
                .setApp(System.getProperty("user.dir") + "/" + ConfigReader.getAppPath())
                .setAppActivity(ConfigReader.getAppActivity())
                .setAdbExecTimeout(Duration.ofSeconds(ConfigReader.getAdbExecTimeout()))
                .setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getNewCommandTimeout()))
                .setAppWaitDuration(Duration.ofSeconds(ConfigReader.getAppWaitDuration()));

        try {
            URL appiumServerUrl = new URL(ConfigReader.getAppiumServerUrl());
            driver.set(new AndroidDriver(appiumServerUrl, options));
            driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public static AndroidDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
