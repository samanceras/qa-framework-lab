package com.framework.lab.tests;

import com.framework.lab.base.BaseTest;
import com.framework.lab.pages.JavaScriptAlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class JavaScriptAlertsTest extends BaseTest {

    @Test(groups = {"ui"})
    public void acceptAlert() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver);
        page.open();
        page.acceptAlert();
        Assert.assertEquals(page.getResult(), "You successfully clicked an alert");
    }

    @Test(groups = {"ui"})
    public void dismissConfirm() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver);
        page.open();
        page.dismissConfirm();
        Assert.assertEquals(page.getResult(), "You clicked: Cancel");
    }

    @Test(groups = {"ui"})
    public void answerPrompt() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver);
        page.open();
        page.answerPrompt("Selenium");
        Assert.assertEquals(page.getResult(), "You entered: Selenium");
    }
}
