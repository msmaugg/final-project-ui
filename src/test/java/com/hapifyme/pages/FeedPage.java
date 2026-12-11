package com.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class FeedPage {


    private static final String PAGE_PATH = "/index.php";

    private final SelenideElement postInput = $("#post_text");
    private final SelenideElement postButton = $("#post_button");
    private final SelenideElement loggedInMarker = $(".user_profile_card");

    private static final String POST_BODY_LOCATOR = ".post_body_content";

    public FeedPage openPage() {
        open(PAGE_PATH);
        postInput.shouldBe(visible);
        return this;
    }

    public void shouldBeDisplayed() {
        loggedInMarker.shouldBe(visible);
        postInput.shouldBe(visible);
    }

    public void createPost(String message) {
        postInput.setValue(message);
        postButton.click();
    }

    public void shouldContainPost(String message) {
        $$(POST_BODY_LOCATOR).findBy(text(message)).shouldBe(visible);
    }
}
