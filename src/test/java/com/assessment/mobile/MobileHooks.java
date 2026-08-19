package com.assessment.mobile;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class MobileHooks {
    @Before("@mobile")
    public void startDriver() { DriverManager.start(); }

    @After(value = "@mobile", order = 1)
    public void captureFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] png = ((TakesScreenshot) DriverManager.driver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", "failure-" + scenario.getName());
            scenario.attach(DriverManager.driver().getPageSource().getBytes(), "text/xml", "page-source");
        }
    }

    @After(value = "@mobile", order = 0)
    public void stopDriver() { DriverManager.stop(); }
}
