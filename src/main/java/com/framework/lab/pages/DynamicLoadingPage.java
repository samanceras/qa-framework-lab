package com.framework.lab.pages;

import com.framework.lab.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage extends BasePage {

    private final By startButton = By.cssSelector("#start button");
    private final By loadingIndicator = By.id("loading");
    private final By finishText = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected String path() {
        return "/dynamic_loading/1";
    }

    public void start() {
        click(startButton);
    }

    /** Waits for the spinner to disappear and returns the revealed text. */
    public String waitForFinishText() {
        waits.invisible(loadingIndicator);
        return textOf(finishText);
    }
}
