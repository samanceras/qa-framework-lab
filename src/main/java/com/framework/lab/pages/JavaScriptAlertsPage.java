package com.framework.lab.pages;

import com.framework.lab.base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertsPage extends BasePage {

    private final By alertButton = By.cssSelector("button[onclick='jsAlert()']");
    private final By confirmButton = By.cssSelector("button[onclick='jsConfirm()']");
    private final By promptButton = By.cssSelector("button[onclick='jsPrompt()']");
    private final By result = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected String path() {
        return "/javascript_alerts";
    }

    public void acceptAlert() {
        click(alertButton);
        waits.alert().accept();
    }

    public void dismissConfirm() {
        click(confirmButton);
        waits.alert().dismiss();
    }

    public void answerPrompt(String text) {
        click(promptButton);
        Alert prompt = waits.alert();
        prompt.sendKeys(text);
        prompt.accept();
    }

    public String getResult() {
        return textOf(result);
    }
}
