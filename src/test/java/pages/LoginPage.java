package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.shadowDeepCss;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    public static final String USER_EMAIL = "nyutyan@gmail.com";
    public static final String USER_PASSWORD = "vaDf7(rSR(VU:/U";
    public static final String WRONG_EMAIL = "anna@test.ru";
    public static final String WRONG_PASSWORD = "123";
    public static final String REQUIRED_FIELD_MESSAGE = "This field is required";

    private final SelenideElement acceptCookieBtn = $(shadowDeepCss("#accept, #uc-ccpa-ok-button"));
    private final SelenideElement email = $("input[name='email']");
    private final SelenideElement password = $("input[name='password']");
    private final SelenideElement rememberCheckbox = $("[name='remember']");
    private final SelenideElement signInButton = $x("//*[text()='Sign in']");

    private final SelenideElement emailRequiredError = $x(
            "//input[@name='email']/following::small[normalize-space()='" + REQUIRED_FIELD_MESSAGE + "'][1]");

    private final SelenideElement passwordRequiredError = $x(
            "//input[@name='password']/following::small[normalize-space()='" + REQUIRED_FIELD_MESSAGE + "'][1]");

    public void openLoginPage() {
        open("login");
    }

    public void acceptCookies() {
        acceptCookieBtn.shouldBe(clickable).click();
    }

    public void assertCheckboxChecked() {
        rememberCheckbox.shouldHave(attribute("checked"));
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

    public void assertEmailFieldRequiredError() {
        emailRequiredError.shouldBe(visible);
    }

    public void assertPasswordFieldRequiredError() {
        passwordRequiredError.shouldBe(visible);
    }
}
