package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Two flavours of late content: an element that is hidden, and one that does not exist yet. */
public class DynamicLoadingPage extends BasePage {

    private static final By START = By.cssSelector("#start button");
    private static final By LOADING = By.id("loading");
    private static final By RESULT = By.cssSelector("#finish h4");

    @Step("Open dynamic loading example {example}")
    public DynamicLoadingPage open(int example) {
        open("/dynamic_loading/" + example);
        return this;
    }

    @Step("Start loading and wait for the result")
    public String startAndWaitForResult() {
        click(START);
        // Wait for the spinner to come and go, then for the result to be visible.
        wait.until(ExpectedConditions.invisibilityOfElementLocated(LOADING));
        return text(RESULT);
    }
}
