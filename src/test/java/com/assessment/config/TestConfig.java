package com.assessment.config;

import java.time.Duration;

public final class TestConfig {
    private TestConfig() {}

    public static String value(String key, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) return systemValue;
        String envValue = System.getenv(key.toUpperCase().replace('.', '_'));
        return envValue == null || envValue.isBlank() ? defaultValue : envValue;
    }

    public static String apiBaseUrl() { return value("api.base.url", "https://api.zippopotam.us"); }
    public static String appiumUrl() { return value("appium.url", "http://127.0.0.1:4723"); }
    public static String platformName() { return value("platform.name", "Android"); }
    public static String deviceName() { return value("device.name", "Android Emulator"); }
    public static String udid() { return value("device.udid", ""); }
    public static String appPath() { return value("app.path", ""); }
    public static Duration waitTimeout() { return Duration.ofSeconds(Long.parseLong(value("wait.seconds", "20"))); }
}
