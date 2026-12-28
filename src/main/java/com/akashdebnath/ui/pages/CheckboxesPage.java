package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage extends BasePage {

    private static final By CHECKBOXES = By.cssSelector("#checkboxes input[type='checkbox']");

    @Step("Open checkboxes")
    public CheckboxesPage open() {
        open("/checkboxes");
        visible(CHECKBOXES);
        return this;
    }

    @Step("Set checkbox {index} to {checked}")
    public CheckboxesPage set(int index, boolean checked) {
        WebElement box = boxes().get(index);
        if (box.isSelected() != checked) {
            box.click();
        }
        return this;
    }

    public List<Boolean> states() {
        return boxes().stream().map(WebElement::isSelected).toList();
    }

    private List<WebElement> boxes() {
        return driver.findElements(CHECKBOXES);
    }
}
