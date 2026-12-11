package com.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SearchPage {

    private final SelenideElement searchInput = $("#search_text_input");
    private static final String RESULT_LINK_TEMPLATE = ".search_results a.live_search_link[href='{username}']";

    public void searchFor(String name) {
        searchInput.shouldBe(visible).setValue(name);   // fără pressEnter()
    }

    public void openProfile(String username) {
        $(RESULT_LINK_TEMPLATE.replace("{username}", username)).shouldBe(visible).click();
    }
}
