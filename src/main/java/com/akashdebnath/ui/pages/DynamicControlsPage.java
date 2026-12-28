package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Controls that change asynchronously after a click: the classic source of flaky tests. */
public class DynamicControlsPage extends BasePage {

    private static final By CHECKBOX = By.id("checkbox");
    private static final By CHECKBOX_BUTTON = By.cssSelector("#checkbox-example button");
    private static final By INPUT = By.cssSelector("#input-example input");
    private static final By INPUT_BUTTON = By.cssSelector("#input-example button");
    private static final By MESSAGE = By.id("message");

    @Step("Open dynamic controls")
    public DynamicControlsPage open() {
        open("/dynamic_controls");
        visible(CHECKBOX);
        return this;
    }

    @Step("Remove the checkbox")
    public DynamicControlsPage removeCheckbox() {
        WebElement checkbox = driver.findElement(CHECKBOX);
        click(CHECKBOX_BUTTON);
        wait.until(ExpectedConditions.stalenessOf(checkbox));
        return this;
    }

    @Step("Add the checkbox back")
    public DynamicControlsPage addCheckbox() {
        click(CHECKBOX_BUTTON);
        visible(CHECKBOX);
        return this;
    }

    @Step("Enable the text field")
    public DynamicControlsPage enableInput() {
        click(INPUT_BUTTON);
        wait.until(ExpectedConditions.elementToBeClickable(INPUT));
        return this;
    }

    @Step("Type into the text field")
    public DynamicControlsPage typeIntoInput(String text) {
        type(INPUT, text);
        return this;
    }

    public boolean isCheckboxPresent() {
        return !driver.findElements(CHECKBOX).isEmpty();
    }

    public boolean isInputEnabled() {
        return driver.findElement(INPUT).isEnabled();
    }

    public String inputValue() {
        return driver.findElement(INPUT).getDomProperty("value");
    }

    public String message() {
        return text(MESSAGE);
    }
}
