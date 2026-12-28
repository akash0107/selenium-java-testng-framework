package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JavaScriptAlertsPage extends BasePage {

    private static final By ALERT_BUTTON = By.xpath("//button[text()='Click for JS Alert']");
    private static final By CONFIRM_BUTTON = By.xpath("//button[text()='Click for JS Confirm']");
    private static final By PROMPT_BUTTON = By.xpath("//button[text()='Click for JS Prompt']");
    private static final By RESULT = By.id("result");

    @Step("Open JavaScript alerts")
    public JavaScriptAlertsPage open() {
        open("/javascript_alerts");
        return this;
    }

    @Step("Accept the alert")
    public String acceptAlert() {
        click(ALERT_BUTTON);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    @Step("Answer the confirm with {accept}")
    public JavaScriptAlertsPage answerConfirm(boolean accept) {
        click(CONFIRM_BUTTON);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        if (accept) {
            alert.accept();
        } else {
            alert.dismiss();
        }
        return this;
    }

    @Step("Type {answer} into the prompt")
    public JavaScriptAlertsPage answerPrompt(String answer) {
        click(PROMPT_BUTTON);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(answer);
        alert.accept();
        return this;
    }

    public String result() {
        return text(RESULT);
    }
}
