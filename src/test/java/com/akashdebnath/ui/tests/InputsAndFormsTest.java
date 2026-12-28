package com.akashdebnath.ui.tests;

import com.akashdebnath.ui.pages.CheckboxesPage;
import com.akashdebnath.ui.pages.DropdownPage;
import com.akashdebnath.ui.pages.FileUploadPage;
import com.akashdebnath.ui.pages.KeyPressesPage;
import io.qameta.allure.Feature;
import org.openqa.selenium.Keys;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Inputs and forms")
public class InputsAndFormsTest extends BaseTest {

    @Test(groups = "regression", description = "Checkboxes can be ticked and unticked independently")
    public void checkboxesToggleIndependently() {
        CheckboxesPage page = new CheckboxesPage().open();
        assertThat(page.states()).containsExactly(false, true);

        page.set(0, true).set(1, false);

        assertThat(page.states()).containsExactly(true, false);
    }

    @Test(groups = "regression", description = "The dropdown lists its options and keeps the choice")
    public void dropdownSelection() {
        DropdownPage page = new DropdownPage().open();
        assertThat(page.options()).containsExactly("Please select an option", "Option 1", "Option 2");

        page.choose("Option 2");

        assertThat(page.selected()).isEqualTo("Option 2");
    }

    @DataProvider
    public Object[][] keys() {
        return new Object[][]{{Keys.TAB, "TAB"}, {Keys.ESCAPE, "ESCAPE"}, {Keys.SPACE, "SPACE"}, {Keys.ARROW_UP, "UP"}};
    }

    @Test(dataProvider = "keys", groups = "regression", description = "Special keys are reported by name")
    public void specialKeysAreRecognised(Keys key, String expectedName) {
        assertThat(new KeyPressesPage().open().press(key).result()).isEqualTo("You entered: " + expectedName);
    }

    @Test(groups = {"smoke", "regression"}, description = "A file is uploaded and its name confirmed")
    public void fileUpload() throws URISyntaxException, IOException {
        Path file = Path.of(Objects.requireNonNull(getClass().getResource("/files/upload-sample.txt")).toURI());
        assertThat(Files.size(file)).isPositive();

        FileUploadPage page = new FileUploadPage().open().upload(file);

        assertThat(page.heading()).isEqualTo("File Uploaded!");
        assertThat(page.uploadedFileName()).isEqualTo("upload-sample.txt");
    }

}
