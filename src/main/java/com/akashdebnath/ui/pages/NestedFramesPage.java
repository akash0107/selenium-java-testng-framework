package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Walks the frame tree: top > left/middle/right, and bottom. Always returns to the main document. */
public class NestedFramesPage extends BasePage {

    @Step("Open nested frames")
    public NestedFramesPage open() {
        open("/nested_frames");
        return this;
    }

    @Step("Read the {frame} frame inside the top frame")
    public String topFrameText(String frame) {
        try {
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-top"));
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-" + frame));
            return driver.findElement(By.tagName("body")).getText().trim();
        } finally {
            driver.switchTo().defaultContent();
        }
    }

    @Step("Read the bottom frame")
    public String bottomFrameText() {
        try {
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-bottom"));
            return driver.findElement(By.tagName("body")).getText().trim();
        } finally {
            driver.switchTo().defaultContent();
        }
    }
}
