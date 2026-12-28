package com.akashdebnath.ui.tests;

import com.akashdebnath.ui.pages.DynamicControlsPage;
import com.akashdebnath.ui.pages.DynamicLoadingPage;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/** Content that appears or changes seconds after a click. No sleeps: every step waits for a condition. */
@Feature("Dynamic content")
public class DynamicContentTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "A hidden element becomes visible after loading")
    public void hiddenElementAppearsAfterLoading() {
        assertThat(new DynamicLoadingPage().open(1).startAndWaitForResult()).isEqualTo("Hello World!");
    }

    @Test(groups = "regression", description = "An element that doesn't exist yet is rendered after loading")
    public void lateRenderedElementAppearsAfterLoading() {
        assertThat(new DynamicLoadingPage().open(2).startAndWaitForResult()).isEqualTo("Hello World!");
    }

    @Test(groups = "regression", description = "A checkbox can be removed and added back")
    public void checkboxIsRemovedAndRestored() {
        DynamicControlsPage page = new DynamicControlsPage().open().removeCheckbox();
        assertThat(page.isCheckboxPresent()).isFalse();
        assertThat(page.message()).isEqualTo("It's gone!");

        page.addCheckbox();
        assertThat(page.isCheckboxPresent()).isTrue();
        assertThat(page.message()).isEqualTo("It's back!");
    }

    @Test(groups = "regression", description = "A disabled text field can be enabled and typed into")
    public void disabledInputCanBeEnabled() {
        DynamicControlsPage page = new DynamicControlsPage().open();
        assertThat(page.isInputEnabled()).isFalse();

        page.enableInput().typeIntoInput("Selenium waits for me");

        assertThat(page.message()).isEqualTo("It's enabled!");
        assertThat(page.inputValue()).isEqualTo("Selenium waits for me");
    }
}
