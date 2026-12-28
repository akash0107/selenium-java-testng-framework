package com.akashdebnath.ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

/**
 * The columns use the HTML5 drag-and-drop API, which WebDriver's Actions cannot trigger in
 * Chromium-based browsers. The page object fires the same DragEvents the browser would, so the
 * page's own handlers run and the test still checks real behaviour.
 */
public class DragAndDropPage extends BasePage {

    private static final By COLUMN_A = By.id("column-a");
    private static final By COLUMN_B = By.id("column-b");

    private static final String HTML5_DRAG_AND_DROP = """
            const source = arguments[0], target = arguments[1];
            const data = new DataTransfer();
            const fire = (el, type) => el.dispatchEvent(new DragEvent(type, { bubbles: true, cancelable: true, dataTransfer: data }));
            fire(source, 'dragstart');
            fire(target, 'dragenter');
            fire(target, 'dragover');
            fire(target, 'drop');
            fire(source, 'dragend');
            """;

    @Step("Open drag and drop")
    public DragAndDropPage open() {
        open("/drag_and_drop");
        visible(COLUMN_A);
        return this;
    }

    @Step("Drag column A onto column B")
    public DragAndDropPage dragAOntoB() {
        js(HTML5_DRAG_AND_DROP, driver.findElement(COLUMN_A), driver.findElement(COLUMN_B));
        return this;
    }

    public String firstColumnHeader() {
        return text(By.cssSelector("#column-a header"));
    }

    public String secondColumnHeader() {
        return text(By.cssSelector("#column-b header"));
    }
}
