package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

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
        // Headless Chrome in CI occasionally drops a click that lands while the page is still settling.
        // A click that did not navigate is safe to repeat, so retry it once before the full wait.
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.urlMatches(".*/login$"));
        } catch (org.openqa.selenium.TimeoutException notYet) {
            click(LOGOUT);
            wait.until(ExpectedConditions.urlMatches(".*/login$"));
        }
        return new LoginPage();
    }
}
