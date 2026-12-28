package com.akashdebnath.ui.tests;

import com.akashdebnath.ui.pages.JavaScriptAlertsPage;
import com.akashdebnath.ui.pages.NestedFramesPage;
import com.akashdebnath.ui.pages.ShadowDomPage;
import com.akashdebnath.ui.pages.WindowsPage;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/** The parts of a browser that live outside the normal DOM: dialogs, windows, frames and shadow roots. */
@Feature("Browser features")
public class BrowserFeaturesTest extends BaseTest {

    @Test(groups = "regression", description = "A JS alert is read and accepted")
    public void alertIsAccepted() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage().open();

        assertThat(page.acceptAlert()).isEqualTo("I am a JS Alert");
        assertThat(page.result()).isEqualTo("You successfully clicked an alert");
    }

    @Test(groups = "regression", description = "A JS confirm can be cancelled")
    public void confirmIsDismissed() {
        assertThat(new JavaScriptAlertsPage().open().answerConfirm(false).result()).isEqualTo("You clicked: Cancel");
    }

    @Test(groups = "regression", description = "Text typed into a JS prompt reaches the page")
    public void promptReceivesText() {
        assertThat(new JavaScriptAlertsPage().open().answerPrompt("Akash").result()).isEqualTo("You entered: Akash");
    }

    @Test(groups = {"smoke", "regression"}, description = "A link opens a new window, which can be closed")
    public void newWindowOpensAndCloses() {
        WindowsPage page = new WindowsPage().open().openNewWindowAndSwitch();
        assertThat(page.title()).isEqualTo("New Window");
        assertThat(page.heading()).isEqualTo("New Window");

        page.closeAndReturn();
        assertThat(page.windowCount()).isEqualTo(1);
        assertThat(page.heading()).isEqualTo("Opening a new window");
    }

    @Test(groups = "regression", description = "Each nested frame shows its own content")
    public void nestedFramesAreReadable() {
        NestedFramesPage page = new NestedFramesPage().open();

        assertThat(page.topFrameText("left")).isEqualTo("LEFT");
        assertThat(page.topFrameText("middle")).isEqualTo("MIDDLE");
        assertThat(page.topFrameText("right")).isEqualTo("RIGHT");
        assertThat(page.bottomFrameText()).isEqualTo("BOTTOM");
    }

    @Test(groups = "regression", description = "Shadow roots render their template and project slotted text")
    public void shadowDomIsReadable() {
        ShadowDomPage page = new ShadowDomPage().open();

        assertThat(page.hostCount()).isEqualTo(2);
        // The template paints its paragraph grey (#666) inside each shadow root.
        assertThat(page.shadowParagraphStyles()).containsOnly("rgba(102, 102, 102, 1)");
        assertThat(page.slottedText().getFirst()).isEqualTo("Let's have some different text!");
    }
}
