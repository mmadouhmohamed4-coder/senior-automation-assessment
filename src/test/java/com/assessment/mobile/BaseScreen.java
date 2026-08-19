package com.assessment.mobile;

import com.assessment.config.TestConfig;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public abstract class BaseScreen {
    protected final WebDriverWait wait = new WebDriverWait(DriverManager.driver(), TestConfig.waitTimeout());

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) { clickable(locator).click(); }
    protected List<WebElement> all(By locator) { return DriverManager.driver().findElements(locator); }
    protected By text(String value) { return AppiumBy.androidUIAutomator("new UiSelector().text(\"" + value + "\")"); }
    protected By textContains(String value) { return AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + value + "\")"); }
}
