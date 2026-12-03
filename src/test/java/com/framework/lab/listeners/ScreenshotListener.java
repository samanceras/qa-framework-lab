package com.framework.lab.listeners;

import com.framework.lab.base.DriverFactory;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

/** Attaches a screenshot to the Allure report whenever a UI test fails. */
public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        if (!DriverFactory.hasDriver()) {
            return;
        }
        byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Screenshot on failure - " + result.getName(), "image/png",
                new ByteArrayInputStream(screenshot), "png");
    }
}
