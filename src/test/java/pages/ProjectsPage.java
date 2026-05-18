package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ProjectsPage {

    /** Заголовок по тексту, без CSS Modules-хэша в классе */
    private final SelenideElement projectsHeader = $x("//h1[normalize-space()='Projects']");
    private final SelenideElement createNewProjectButton = $x("//button[.//span[text()='Create new project']]");
    private final ElementsCollection projectsTable = $$("table tbody tr");

    public void assertProjectsHeaderVisible() {
        projectsHeader.shouldBe(visible);
    }

    public void assertCreateNewProjectButtonVisible() {
        createNewProjectButton.shouldBe(visible);
    }

    public void assertCreateNewProjectButtonBackgroundColor() {
        createNewProjectButton.shouldHave(cssValue("background-color", "rgba(101, 104, 229, 1)"));
    }

    /** Проверяет, что в таблице не меньше {@code minRows} строк (включительно) */
    public void assertProjectTableHasAtLeast(int minRows) {
        projectsTable.shouldHave(sizeGreaterThanOrEqual(minRows));
    }

    public void assertProjectRowWithNameVisible(String projectName) {
        projectsTable.findBy(text(projectName)).shouldBe(visible);
    }
}
