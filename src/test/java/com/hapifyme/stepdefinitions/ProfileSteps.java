package com.hapifyme.stepdefinitions;

import com.hapifyme.config.TestConfig;
import com.hapifyme.pages.ProfilePage;
import com.hapifyme.pages.SearchPage;
import com.hapifyme.pages.SettingsPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

public class ProfileSteps {

    private final SearchPage searchPage = new SearchPage();
    private final ProfilePage profilePage = new ProfilePage();
    private final SettingsPage settingsPage = new SettingsPage();
    private Map<String, String> newDetails;
    private Map<String, String> originalDetails;

    @When("the user searches for the friend by name")
    public void theUserSearchesForTheFriend() {
        searchPage.searchFor(TestConfig.get("search.fullname"));
    }

    @When("the user opens the friend's profile from the results")
    public void theUserOpensTheFriendsProfile() {
        searchPage.openProfile(TestConfig.get("search.username"));
    }

    @Then("the friend's profile page is displayed")
    public void theFriendsProfileIsDisplayed() {
        profilePage.shouldBelongTo(TestConfig.get("search.username"), TestConfig.get("search.fullname"));
    }

    @Given("the user is on the settings page")
    public void theUserIsOnTheSettingsPage() {
        settingsPage.openPage();
    }

    @When("the user updates the profile details:")
    public void theUserUpdatesTheProfileDetails(DataTable table) {
        originalDetails = settingsPage.currentDetails();
        newDetails = table.asMap(String.class, String.class);
        settingsPage.updateDetails(newDetails);
    }

    @Then("the settings success message is displayed")
    public void theSuccessMessageIsDisplayed() {
        settingsPage.shouldShowMessage(TestConfig.get("settings.success.message"));
    }

    @Then("the settings form keeps the new details")
    public void theSettingsFormKeepsTheNewDetails() {
        settingsPage.openPage().shouldHaveDetails(newDetails);
    }

    @After(value = "@editProfile", order = 20000)
    public void restoreOriginalDetails() {
        if (originalDetails != null) {
            settingsPage.openPage().updateDetails(originalDetails);
        }
    }
}
