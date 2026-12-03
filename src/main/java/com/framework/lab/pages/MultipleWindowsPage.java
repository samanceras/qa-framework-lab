package com.framework.lab.pages;

import com.framework.lab.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MultipleWindowsPage extends BasePage {

    private final By openWindowLink = By.linkText("Click Here");
    private final By heading = By.tagName("h3");

    public MultipleWindowsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected String path() {
        return "/windows";
    }

    /** Opens the new window, switches to it and returns the original window handle. */
    public String openAndSwitchToNewWindow() {
        String original = driver.getWindowHandle();
        click(openWindowLink);
        waits.numberOfWindowsToBe(2);
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(original)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        return original;
    }

    public void closeAndReturnTo(String windowHandle) {
        driver.close();
        driver.switchTo().window(windowHandle);
    }

    public String getHeading() {
        return textOf(heading);
    }
}
