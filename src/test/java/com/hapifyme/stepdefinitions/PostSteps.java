package com.hapifyme.stepdefinitions;

import com.hapifyme.pages.FeedPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PostSteps {

    private final FeedPage feedPage = new FeedPage();
    private String postedMessage;

    @Given("the user is on the news feed")
    public void theUserIsOnTheNewsFeed() {
        feedPage.openPage();
    }

    @When("the user publishes the post {string}")
    public void theUserPublishesThePost(String message) {
        // sufix unic: altfel testul ar putea gasi o postare dintr-o rulare veche
        postedMessage = message + " " + System.currentTimeMillis();
        feedPage.createPost(postedMessage);
    }

    @Then("the post appears in the feed")
    public void thePostAppearsInTheFeed() {
        feedPage.shouldContainPost(postedMessage);
    }
}
