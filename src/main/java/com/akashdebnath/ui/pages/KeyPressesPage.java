package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class KeyPressesPage extends BasePage {

    private static final By TARGET = By.id("target");
    private static final By RESULT = By.id("result");

    @Step("Open key presses")
    public KeyPressesPage open() {
        open("/key_presses");
        return this;
    }

    @Step("Press {key}")
    public KeyPressesPage press(Keys key) {
        visible(TARGET).sendKeys(key);
        return this;
    }

    public String result() {
        return text(RESULT);
    }
}
