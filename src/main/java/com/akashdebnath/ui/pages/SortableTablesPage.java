package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Reads table columns by header name, so the tests survive column reordering. */
public class SortableTablesPage extends BasePage {

    private static final By TABLE = By.id("table1");

    @Step("Open sortable tables")
    public SortableTablesPage open() {
        open("/tables");
        visible(TABLE);
        return this;
    }

    @Step("Sort by {column}")
    public SortableTablesPage sortBy(String column) {
        header(column).click();
        return this;
    }

    public List<String> column(String column) {
        int index = headers().indexOf(column) + 1;
        if (index == 0) {
            throw new IllegalArgumentException("No column named " + column + " in " + headers());
        }
        return driver.findElements(By.cssSelector("#table1 tbody tr td:nth-of-type(" + index + ")"))
                .stream().map(WebElement::getText).map(String::trim).toList();
    }

    private List<String> headers() {
        return driver.findElements(By.cssSelector("#table1 thead th")).stream()
                .map(WebElement::getText).map(String::trim).toList();
    }

    private WebElement header(String column) {
        return driver.findElements(By.cssSelector("#table1 thead th")).stream()
                .filter(th -> th.getText().trim().equals(column))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No column named " + column));
    }
}
