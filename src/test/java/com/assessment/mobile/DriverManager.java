package com.assessment.mobile;

import com.assessment.config.TestConfig;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;

public final class DriverManager {
    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {}

    public static void start() {
        if (!TestConfig.platformName().equalsIgnoreCase("Android")) {
            throw new IllegalArgumentException("This submission's executable mobile target is Android. " +
                    "Add an XCUITest driver implementation before setting platform.name=iOS.");
        }
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(TestConfig.deviceName())
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity")
                .setAutomationName("UiAutomator2")
                .setNoReset(false)
                .setNewCommandTimeout(java.time.Duration.ofSeconds(120));
        if (!TestConfig.udid().isBlank()) options.setUdid(TestConfig.udid());
        if (!TestConfig.appPath().isBlank()) options.setApp(TestConfig.appPath());
        try {
            DRIVER.set(new AndroidDriver(URI.create(TestConfig.appiumUrl()).toURL(), options));
        } catch (MalformedURLException exception) {
            throw new IllegalArgumentException("Invalid Appium URL: " + TestConfig.appiumUrl(), exception);
        }
    }

    public static AppiumDriver driver() {
        AppiumDriver driver = DRIVER.get();
        if (driver == null) throw new IllegalStateException("The mobile driver has not been started");
        return driver;
    }

    public static void stop() {
        AppiumDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}
