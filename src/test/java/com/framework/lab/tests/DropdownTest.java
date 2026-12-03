package com.framework.lab.tests;

import com.framework.lab.base.BaseTest;
import com.framework.lab.pages.DropdownPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DropdownTest extends BaseTest {

    @Test(groups = {"ui"}, description = "User can select an option from the dropdown")
    public void selectOption() {
        DropdownPage dropdownPage = new DropdownPage(driver);
        dropdownPage.open();
        dropdownPage.selectByVisibleText("Option 2");

        Assert.assertEquals(dropdownPage.getSelectedOption(), "Option 2");
    }
}
