package tests;

import org.testng.annotations.Test;

import static pages.LoginPage.*;

public class LoginTest extends BaseTest {

    @Test
    public void successfulLogin() {
        loginPage.openLoginPage();
        loginPage.acceptCookies();
        loginPage.assertCheckboxChecked();
        loginPage.login(USER_EMAIL, USER_PASSWORD);

        projectsPage.assertProjectsHeaderVisible();
        projectsPage.assertCreateNewProjectButtonVisible();
        projectsPage.assertCreateNewProjectButtonBackgroundColor();
        projectsPage.assertProjectTableHasMoreThan(10);
        projectsPage.assertProjectRowWithNameVisible("Автомойка");
    }

    @Test
    public void emptyEmailAndPassword() {
        loginPage.openLoginPage();
        loginPage.acceptCookies();
        loginPage.enterEmptyCreds();

        loginPage.assertEmailFieldRequiredError();
        loginPage.assertPasswordFieldRequiredError();
    }

    @Test
    public void wrongEmailAndPassword() {
        loginPage.openLoginPage();
        loginPage.acceptCookies();
        loginPage.login(WRONG_EMAIL, WRONG_PASSWORD);

        resetPage.assertRedirectToResetPage();
        resetPage.assertWrongEmailAndPasswordNotice();
    }
}
