package com.akashdebnath.ui.listeners;

import com.akashdebnath.ui.driver.DriverManager;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * On failure, attaches a screenshot, the page source and the URL to the Allure report,
 * and saves the screenshot under target/screenshots for CI artifacts.
 * Runs before @AfterMethod closes the browser.
 */
public class FailureEvidenceListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        if (!DriverManager.isRunning()) {
            return;
        }
        WebDriver driver = DriverManager.driver();
        String name = result.getTestClass().getRealClass().getSimpleName() + "." + result.getMethod().getMethodName();
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.attachment("Screenshot", "image/png", new ByteArrayInputStream(png), AttachmentOptions.withFileExtension(".png"));
            Path dir = Files.createDirectories(Path.of("target", "screenshots"));
            Files.write(dir.resolve(name + ".png"), png);

            Allure.attachment("URL", driver.getCurrentUrl());
            Allure.attachment("Page source", "text/html",
                    new ByteArrayInputStream(driver.getPageSource().getBytes(StandardCharsets.UTF_8)),
                    AttachmentOptions.withFileExtension(".html"));
        } catch (IOException | RuntimeException e) {
            // Evidence is best effort; never hide the real failure behind a reporting error.
            System.err.println("Could not capture failure evidence for " + name + ": " + e.getMessage());
        }
    }
}
