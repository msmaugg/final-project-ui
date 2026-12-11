package com.hapifyme.stepdefinitions;

import com.hapifyme.config.TestConfig;
import com.hapifyme.pages.FeedPage;
import com.hapifyme.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final FeedPage feedPage = new FeedPage();

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage.openPage();
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        loginPage.login(TestConfig.get("user.email"), TestConfig.get("user.password"));
    }

    @When("the user logs in with email {string} and password {string}")
    public void theUserLogsInWith(String email, String password) {
        loginPage.login(email, password);
    }

    @Then("the news feed is displayed")
    public void theNewsFeedIsDisplayed() {
        feedPage.shouldBeDisplayed();
    }

    @Then("the login error message is displayed")
    public void theLoginErrorIsDisplayed() {
        loginPage.shouldShowError(TestConfig.get("login.error.message"));
        loginPage.shouldBeDisplayed();
    }
}
