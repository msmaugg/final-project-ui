package com.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    private static final String PAGE_PATH = "/login_register.php";

    private final SelenideElement emailInput = $("#emailId");
    private final SelenideElement passwordInput = $("#passwordId");
    private final SelenideElement loginButton = $("input[name='login_button']");
    private final SelenideElement errorMessage = $("#log_inv");

    public LoginPage openPage() {
        open(PAGE_PATH);
        emailInput.shouldBe(visible);
        return this;
    }

    public void login(String email, String password) {
        emailInput.setValue(email);
        passwordInput.setValue(password);
        loginButton.click();
    }

    public void shouldShowError(String message) {
        errorMessage.shouldBe(visible).shouldHave(text(message));
    }

    public void shouldBeDisplayed() {
        loginButton.shouldBe(visible);
    }
}
