package tests;

import org.testng.annotations.Test;
import testdata.TestData;

public class LoginTest extends BaseTest {

    @Test
    public void successfulLogin() {
        loginPage.openLoginPage();
        loginPage.acceptCookies();
        loginPage.assertCheckboxChecked();
        loginPage.login(userEmail, userPassword);

        projectsPage.assertProjectsHeaderVisible();
        projectsPage.assertCreateNewProjectButtonVisible();
        projectsPage.assertCreateNewProjectButtonBackgroundColor();
        projectsPage.assertProjectTableHasAtLeast(10);
        projectsPage.assertProjectRowWithNameVisible(TestData.EXPECTED_PROJECT_NAME);
    }

    @Test
    public void emptyEmailAndPassword() {
        loginPage.openLoginPage();
        loginPage.acceptCookies();
        loginPage.enterEmptyCreds();

        loginPage.assertEmailFieldRequiredError(TestData.REQUIRED_FIELD_MESSAGE);
        loginPage.assertPasswordFieldRequiredError(TestData.REQUIRED_FIELD_MESSAGE);
    }

    @Test
    public void wrongEmailAndPassword() {
        loginPage.openLoginPage();
        loginPage.acceptCookies();
        loginPage.login(TestData.WRONG_EMAIL, TestData.WRONG_PASSWORD);

        resetPage.assertRedirectToResetPage(TestData.RESET_PAGE_URL);
        resetPage.assertWrongEmailAndPasswordNotice();
    }
}
