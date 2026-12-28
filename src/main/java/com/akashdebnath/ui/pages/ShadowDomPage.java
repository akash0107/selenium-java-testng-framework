package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.support.Color;

import java.util.List;

/** Reads inside open shadow roots with Selenium 4's native getShadowRoot(); no JavaScript needed. */
public class ShadowDomPage extends BasePage {

    private static final By HOSTS = By.tagName("my-paragraph");

    @Step("Open shadow DOM")
    public ShadowDomPage open() {
        open("/shadowdom");
        visible(HOSTS);
        return this;
    }

    public int hostCount() {
        return driver.findElements(HOSTS).size();
    }

    /** The styled paragraph each component renders inside its shadow root. */
    public List<String> shadowParagraphStyles() {
        return driver.findElements(HOSTS).stream()
                .map(host -> {
                    SearchContext root = host.getShadowRoot();
                    // Browsers report colours differently (Chrome rgba, Firefox rgb), so normalise to hex.
                    return Color.fromString(root.findElement(By.cssSelector("p")).getCssValue("background-color")).asHex();
                })
                .toList();
    }

    /** The light-DOM text projected into each component's slot. */
    public List<String> slottedText() {
        return driver.findElements(By.cssSelector("my-paragraph [slot='my-text']")).stream()
                .map(el -> el.getText().trim())
                .toList();
    }
}
