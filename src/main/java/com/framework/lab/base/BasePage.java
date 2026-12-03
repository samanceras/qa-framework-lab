package com.framework.lab.base;

import com.framework.lab.config.ConfigReader;
import com.framework.lab.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtils waits;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtils(driver);
    }

    /** Relative path of the page, e.g. "/login". */
    protected abstract String path();

    public void open() {
        driver.get(ConfigReader.getBaseUrl() + path());
    }

    protected WebElement find(By locator) {
        return waits.visible(locator);
    }

    protected void type(By locator, String text) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void click(By locator) {
        waits.clickable(locator).click();
    }

    protected String textOf(By locator) {
        return find(locator).getText().trim();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
