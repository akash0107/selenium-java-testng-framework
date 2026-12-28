package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class WindowsPage extends BasePage {

    private static final By NEW_WINDOW_LINK = By.linkText("Click Here");
    private static final By HEADING = By.cssSelector(".example h3");

    private String originalHandle;

    @Step("Open multiple windows")
    public WindowsPage open() {
        open("/windows");
        return this;
    }

    @Step("Open a new window and switch to it")
    public WindowsPage openNewWindowAndSwitch() {
        originalHandle = driver.getWindowHandle();
        Set<String> before = driver.getWindowHandles();
        click(NEW_WINDOW_LINK);
        wait.until(ExpectedConditions.numberOfWindowsToBe(before.size() + 1));
        String newHandle = driver.getWindowHandles().stream()
                .filter(h -> !before.contains(h))
                .findFirst()
                .orElseThrow();
        driver.switchTo().window(newHandle);
        return this;
    }

    @Step("Close this window and go back")
    public WindowsPage closeAndReturn() {
        driver.close();
        driver.switchTo().window(originalHandle);
        return this;
    }

    public String heading() {
        return text(HEADING);
    }

    public int windowCount() {
        return driver.getWindowHandles().size();
    }
}
