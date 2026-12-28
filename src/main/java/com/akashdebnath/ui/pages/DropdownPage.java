package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropdownPage extends BasePage {

    private static final By DROPDOWN = By.id("dropdown");

    @Step("Open dropdown")
    public DropdownPage open() {
        open("/dropdown");
        return this;
    }

    @Step("Choose {option}")
    public DropdownPage choose(String option) {
        select().selectByVisibleText(option);
        return this;
    }

    public String selected() {
        return select().getFirstSelectedOption().getText().trim();
    }

    public List<String> options() {
        return select().getOptions().stream().map(WebElement::getText).map(String::trim).toList();
    }

    private Select select() {
        return new Select(visible(DROPDOWN));
    }
}
