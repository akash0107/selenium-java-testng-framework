package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HoversPage extends BasePage {

    private static final By FIGURES = By.cssSelector(".figure");
    private static final By CAPTION = By.cssSelector(".figcaption h5");

    @Step("Open hovers")
    public HoversPage open() {
        open("/hovers");
        visible(FIGURES);
        return this;
    }

    @Step("Hover over avatar {index}")
    public String hoverAndReadCaption(int index) {
        WebElement figure = driver.findElements(FIGURES).get(index);
        new Actions(driver).moveToElement(figure).perform();
        WebElement caption = figure.findElement(CAPTION);
        wait.until(d -> caption.isDisplayed());
        return caption.getText().trim();
    }

    public boolean isCaptionVisible(int index) {
        return driver.findElements(FIGURES).get(index).findElement(CAPTION).isDisplayed();
    }
}
