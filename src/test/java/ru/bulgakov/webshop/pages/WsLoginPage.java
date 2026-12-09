package ru.bulgakov.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WsLoginPage {
    private final SelenideElement pageTitle = $("div.page-title h1");
    private final SelenideElement emailInput = $("input#Email");
    private final SelenideElement passwordInput = $("input#Password");
    private final SelenideElement rememberMeInput = $("input#RememberMe");
    private final SelenideElement submitLoginInput = $("input.login-button");
    private final ElementsCollection headerLinks = $$("div.header-links ul li a");
    private final SelenideElement fieldValidationEmailError = $("span.field-validation-error");

    @Step("Проверяем, что открылась страница логина")
    public WsLoginPage verifyLoginOpened() {
        pageTitle.shouldHave(text("Welcome, Please Sign In!"));

        return this;
    }

    @Step("Ввести электронную почту {email}")
    public WsLoginPage enterEmail(String email) {
        emailInput.setValue(email);

        return this;
    }

    @Step("Ввести пароль {password}")
    public WsLoginPage enterPassword(String password) {
        passwordInput.setValue(password);

        return this;
    }

    @Step("Клик на чекбокс remember me")
    public WsLoginPage clickOnRememberMe() {
        rememberMeInput.click();

        return this;
    }

    @Step("Подтвердить авторизацию")
    public WsLoginPage submitLogin() {
        submitLoginInput.click();

        return this;
    }

    @Step("Проверить, что появилось сообщение с ошибкой валидации почты")
    public WsLoginPage verifyEmailValidationErrorAppear() {
        fieldValidationEmailError.shouldBe(visible);

        return this;
    }

    @Step("Проверка успешного логина пользователя по email - {email}")
    public WsLoginPage checkUserLoggedIn(String email) {
        headerLinks.get(0).shouldHave(text(email));

        return this;
    }
}
