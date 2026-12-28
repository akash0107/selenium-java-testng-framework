package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN = By.cssSelector("#login button[type='submit']");
    private static final By FLASH = By.id("flash");

    @Step("Open the login page")
    public LoginPage open() {
        open("/login");
        visible(USERNAME);
        return this;
    }

    @Step("Log in as {username}")
    public SecureAreaPage loginAs(String username, String password) {
        submit(username, password);
        return new SecureAreaPage();
    }

    @Step("Try to log in as {username}")
    public LoginPage attemptLogin(String username, String password) {
        submit(username, password);
        return this;
    }

    @Step("Open the secure area without logging in")
    public LoginPage openSecureAreaDirectly() {
        open("/secure");
        return this;
    }

    public String flashMessage() {
        return text(FLASH);
    }

    public boolean isDisplayed() {
        return driver.getCurrentUrl().endsWith("/login") && !driver.findElements(USERNAME).isEmpty();
    }

    private void submit(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN);
    }
}
