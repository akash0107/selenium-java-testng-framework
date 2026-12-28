package com.akashdebnath.ui.pages;

import com.akashdebnath.ui.config.Config;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebElement;

import java.nio.file.Path;

public class FileUploadPage extends BasePage {

    private static final By FILE_INPUT = By.id("file-upload");
    private static final By SUBMIT = By.id("file-submit");
    private static final By UPLOADED = By.id("uploaded-files");
    private static final By HEADING = By.cssSelector(".example h3");

    @Step("Open file upload")
    public FileUploadPage open() {
        open("/upload");
        return this;
    }

    @Step("Upload {file}")
    public FileUploadPage upload(Path file) {
        WebElement input = driver.findElement(FILE_INPUT);
        // On a Selenium Grid the file lives on this machine, not the browser's; the detector streams it over.
        if (Config.gridUrl().isPresent() && input instanceof RemoteWebElement remote) {
            remote.setFileDetector(new LocalFileDetector());
        }
        input.sendKeys(file.toAbsolutePath().toString());
        click(SUBMIT);
        visible(UPLOADED);
        return this;
    }

    public String heading() {
        return text(HEADING);
    }

    public String uploadedFileName() {
        return text(UPLOADED);
    }
}
