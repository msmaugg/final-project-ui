package com.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;

import java.util.LinkedHashMap;
import java.util.Map;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class SettingsPage {

    private static final String PAGE_PATH = "/settings.php";

    private final SelenideElement firstNameInput = $("input[name='first_name']");
    private final SelenideElement lastNameInput = $("input[name='last_name']");
    private final SelenideElement updateButton = $("#save_details");
    private final SelenideElement messageArea = $(".settings_feedback");

    public SettingsPage openPage() {
        open(PAGE_PATH);
        firstNameInput.shouldBe(visible);
        return this;
    }

    /**
     * Cheile din Data Table: "First Name", "Last Name".
     */
    public void updateDetails(Map<String, String> details) {
        details.forEach((field, newValue) -> input(field).setValue(newValue));
        updateButton.click();
    }

    public void shouldShowMessage(String message) {
        messageArea.shouldHave(text(message));
    }

    public void shouldHaveDetails(Map<String, String> details) {
        details.forEach((field, expected) -> input(field).shouldHave(value(expected)));
    }

    private SelenideElement input(String field) {
        switch (field) {
            case "First Name":
                return firstNameInput;
            case "Last Name":
                return lastNameInput;
            default:
                throw new IllegalArgumentException("Camp necunoscut in Data Table: " + field);
        }
    }

    public Map<String, String> currentDetails() {
        Map<String, String> details = new LinkedHashMap<>();
        details.put("First Name", firstNameInput.getValue());
        details.put("Last Name", lastNameInput.getValue());
        return details;
    }
}
