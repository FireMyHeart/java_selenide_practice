package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ProjectsPage {

    private final SelenideElement projectsHeader = $("h1._5GG77s");
    private final SelenideElement createNewProjectButton = $x("//button[.//span[text()='Create new project']]");
    private final ElementsCollection projectsTable = $$("tr.-LrdSz");

    public void assertProjectsHeaderVisible() {
        projectsHeader.shouldHave(text("Projects"));
    }

    public void assertCreateNewProjectButtonVisible() {
        createNewProjectButton.shouldBe(visible);
    }

    public void assertCreateNewProjectButtonBackgroundColor() {
        createNewProjectButton.shouldHave(cssValue("background-color", "rgba(101, 104, 229, 1)"));
    }

    public void assertProjectTableHasMoreThan(int rows) {
        projectsTable.shouldHave(sizeGreaterThan(rows));
    }

    public void assertProjectRowWithNameVisible(String projectName) {
        projectsTable.findBy(text(projectName)).shouldBe(visible);
    }
}
