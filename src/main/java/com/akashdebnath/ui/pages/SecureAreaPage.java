package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SecureAreaPage extends BasePage {

    private static final By HEADING = By.cssSelector(".example h2");
    private static final By FLASH = By.id("flash");
    private static final By LOGOUT = By.cssSelector("a[href='/logout']");

    public SecureAreaPage() {
        wait.until(ExpectedConditions.urlContains("/secure"));
        waitForPageLoad();
        visible(LOGOUT);
    }

    public String heading() {
        return text(HEADING);
    }

    public String flashMessage() {
        return text(FLASH);
    }

    @Step("Log out")
    public LoginPage logout() {
        click(LOGOUT);
        // Wait for the redirect so the next page object never reads the old flash message.
        wait.until(ExpectedConditions.urlMatches(".*/login$"));
        return new LoginPage();
    }
}
