package com.framework.lab.tests;

import com.framework.lab.base.BaseTest;
import com.framework.lab.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "ui"}, description = "User can log in with valid credentials")
    public void validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("tomsmith", "SuperSecretPassword!");

        Assert.assertTrue(loginPage.getFlashMessage().contains("You logged into a secure area!"));
        Assert.assertTrue(loginPage.getCurrentUrl().endsWith("/secure"));
    }

    @Test(groups = {"ui"}, description = "User can log out")
    public void logout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("tomsmith", "SuperSecretPassword!");
        loginPage.logout();

        Assert.assertTrue(loginPage.getFlashMessage().contains("You logged out of the secure area!"));
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"unknownUser", "SuperSecretPassword!", "Your username is invalid!"},
                {"tomsmith", "wrongPassword", "Your password is invalid!"},
                {"", "", "Your username is invalid!"},
        };
    }

    @Test(groups = {"ui"}, dataProvider = "invalidCredentials", description = "Login is rejected with invalid credentials")
    public void invalidLogin(String username, String password, String expectedMessage) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login(username, password);

        Assert.assertTrue(loginPage.getFlashMessage().contains(expectedMessage));
        Assert.assertTrue(loginPage.getCurrentUrl().endsWith("/login"));
    }
}
