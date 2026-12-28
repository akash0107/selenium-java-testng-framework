package com.akashdebnath.ui.tests;

import com.akashdebnath.ui.pages.DragAndDropPage;
import com.akashdebnath.ui.pages.HoversPage;
import com.akashdebnath.ui.pages.SortableTablesPage;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Mouse actions and tables")
public class MouseAndTablesTest extends BaseTest {

    @Test(groups = "regression", description = "Hovering an avatar reveals that user's caption")
    public void hoverRevealsCaption() {
        HoversPage page = new HoversPage().open();
        assertThat(page.isCaptionVisible(1)).isFalse();

        assertThat(page.hoverAndReadCaption(1)).isEqualTo("name: user2");
    }

    @Test(groups = "regression", description = "Dragging column A onto B swaps them")
    public void dragAndDropSwapsColumns() {
        DragAndDropPage page = new DragAndDropPage().open().dragAOntoB();

        assertThat(page.firstColumnHeader()).isEqualTo("B");
        assertThat(page.secondColumnHeader()).isEqualTo("A");
    }

    @Test(groups = "regression", description = "Sorting by Due orders amounts numerically, not as text")
    public void sortByDueIsNumeric() {
        List<BigDecimal> due = new SortableTablesPage().open().sortBy("Due").column("Due").stream()
                .map(s -> new BigDecimal(s.replace("$", "")))
                .toList();

        assertThat(due).isSortedAccordingTo(Comparator.naturalOrder());
    }

    @Test(groups = "regression", description = "Clicking Last Name twice sorts descending")
    public void sortByLastNameDescending() {
        List<String> names = new SortableTablesPage().open().sortBy("Last Name").sortBy("Last Name").column("Last Name");

        assertThat(names).isSortedAccordingTo(Comparator.reverseOrder());
    }
}
