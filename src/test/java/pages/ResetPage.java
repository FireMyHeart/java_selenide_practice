package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlStartingWith;

public class ResetPage {

    private final SelenideElement securityNotice = $x(
            "//span[contains(., 'Security notice:') and contains(., 'Please reset your password')]");

    public void assertRedirectToResetPage(String expectedUrlPrefix) {
        webdriver().shouldHave(urlStartingWith(expectedUrlPrefix));
    }

    public void assertWrongEmailAndPasswordNotice() {
        securityNotice.shouldBe(visible);
        securityNotice.shouldHave(text("Security notice:"));
        securityNotice.shouldHave(text("Please reset your password"));
    }
}
