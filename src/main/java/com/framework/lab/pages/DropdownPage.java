package com.framework.lab.pages;

import com.framework.lab.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {

    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected String path() {
        return "/dropdown";
    }

    private Select select() {
        return new Select(find(dropdown));
    }

    public void selectByVisibleText(String text) {
        select().selectByVisibleText(text);
    }

    public String getSelectedOption() {
        return select().getFirstSelectedOption().getText().trim();
    }
}
