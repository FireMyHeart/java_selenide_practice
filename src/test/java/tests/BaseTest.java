package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.ProjectsPage;
import pages.ResetPage;

import static com.codeborne.selenide.WebDriverRunner.clearBrowserCache;

public class BaseTest {

    LoginPage loginPage = new LoginPage();
    ProjectsPage projectsPage = new ProjectsPage();
    ResetPage resetPage = new ResetPage();

    @BeforeMethod
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = false;
        Configuration.timeout = 15000;
        Configuration.baseUrl = "https://app.qase.io/";
        /*
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);
        setWebDriver(driver);
        */
    }

    @AfterMethod
    public void close() {
        clearBrowserCache();
        Selenide.closeWebDriver();
    }
}
