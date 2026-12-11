package com.hapifyme.stepdefinitions;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import com.hapifyme.config.TestConfig;
import com.hapifyme.pages.FeedPage;
import com.hapifyme.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class Hooks {

    @Before(order = 0)
    public void setUp() {
        Configuration.baseUrl = TestConfig.get("base.url");
        Configuration.browser = System.getProperty("selenide.browser", "chrome");
        Configuration.browserSize = "1366x900";
        Configuration.timeout = 10_000;
    }

    /**
     * Ruleaza doar pentru scenariile marcate cu @logged.
     */
    @Before(value = "@logged", order = 1)
    public void logIn() {
        new LoginPage().openPage()
                .login(TestConfig.get("user.email"), TestConfig.get("user.password"));
        new FeedPage().shouldBeDisplayed();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && WebDriverRunner.hasWebDriverStarted()) {
            byte[] screenshot = ((TakesScreenshot) WebDriverRunner.getWebDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "screenshot");
        }
        closeWebDriver();
    }
}
