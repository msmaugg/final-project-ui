package com.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class ProfilePage {


    private final SelenideElement profileContainer = $(".profile_container");
    private final SelenideElement profileName = $(".profile_hero_name");

    public void shouldBelongTo(String username, String fullName) {
        webdriver().shouldHave(urlContaining(username));
        profileContainer.shouldBe(visible);
        profileName.shouldHave(text(fullName));
    }
}
