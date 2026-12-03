package com.framework.lab.tests;

import com.framework.lab.base.BaseTest;
import com.framework.lab.pages.MultipleWindowsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MultipleWindowsTest extends BaseTest {

    @Test(groups = {"ui"}, description = "User can switch to a new window and back")
    public void switchBetweenWindows() {
        MultipleWindowsPage page = new MultipleWindowsPage(driver);
        page.open();

        String original = page.openAndSwitchToNewWindow();
        Assert.assertEquals(page.getHeading(), "New Window");

        page.closeAndReturnTo(original);
        Assert.assertEquals(page.getHeading(), "Opening a new window");
    }
}
