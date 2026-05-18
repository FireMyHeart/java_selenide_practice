package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.shadowDeepCss;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private final SelenideElement acceptCookieBtn = $(shadowDeepCss("#accept, #uc-ccpa-ok-button"));
    private final SelenideElement email = $("input[name='email']");
    private final SelenideElement password = $("input[name='password']");
    private final SelenideElement rememberCheckbox = $("[name='remember']");
    private final SelenideElement signInButton = $x("//*[text()='Sign in']");

    public void openLoginPage() {
        open("login");
    }

    public void acceptCookies() {
        acceptCookieBtn.shouldBe(clickable).click();
    }

    public void assertCheckboxChecked() {
        rememberCheckbox.shouldHave(attribute("checked"));
        // rememberCheckbox.shouldBe(selected);
    }

    public void login(String email, String password) {
        this.email.setValue(email);
        this.password.setValue(password);
        signInButton.click();
    }

    public void enterEmptyCreds() {
        email.clear();
        password.clear();
        signInButton.click();
    }

    public void assertEmailFieldRequiredError(String expectedMessage) {
        $x("//input[@name='email']/following::small[normalize-space()='" + expectedMessage + "'][1]")
                .shouldBe(visible);
    }

    public void assertPasswordFieldRequiredError(String expectedMessage) {
        $x("//input[@name='password']/following::small[normalize-space()='" + expectedMessage + "'][1]")
                .shouldBe(visible);
    }
}
