package com.framework.lab.tests;

import com.framework.lab.base.BaseTest;
import com.framework.lab.pages.DynamicLoadingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicLoadingTest extends BaseTest {

    @Test(groups = {"ui"}, description = "Hidden element appears after loading, using explicit waits")
    public void hiddenElementAppearsAfterLoading() {
        DynamicLoadingPage page = new DynamicLoadingPage(driver);
        page.open();
        page.start();

        Assert.assertEquals(page.waitForFinishText(), "Hello World!");
    }
}
