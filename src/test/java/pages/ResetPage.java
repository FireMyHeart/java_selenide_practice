package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlStartingWith;

public class ResetPage {

    /** Без завершающего / — подходит и вариант с / в конце */
    public static final String RESET_PAGE_URL = "https://app.qase.io/password/reset";

    private final SelenideElement securityNotice = $("span.mF0fFk");

    public void assertRedirectToResetPage() {
        webdriver().shouldHave(urlStartingWith(RESET_PAGE_URL));
    }

    public void assertWrongEmailAndPasswordNotice() {
        securityNotice.shouldBe(visible);
        securityNotice.shouldHave(text("Security notice:"));
        securityNotice.shouldHave(text("Please reset your password"));
    }
}
