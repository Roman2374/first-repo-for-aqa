package ru.bulgakov.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WsRegistrationPage {
    private final SelenideElement maleGenderRadio = $("input#gender-male");
    private final SelenideElement pageTitle = $("div.page-title");
    private final SelenideElement firstNameInput = $("input#FirstName");
    private final SelenideElement lastNameInput = $("input#LastName");
    private final SelenideElement emailInput = $("input#Email");
    private final SelenideElement passwordInput = $("input#Password");
    private final SelenideElement confirmPasswordInput = $("input#ConfirmPassword");
    private final SelenideElement submitRegistrationButton = $("input#register-button");
    private final SelenideElement resultText = $("div.result");
    private final ElementsCollection headerLinks = $$("div.header-links ul li a");

    @Step("Регистрация нового пользователя")
    public WsRegistrationPage register(String firstName, String lastName, String email, String password) {
        verifyRegistrationOpened()
                .selectMaleGenger()
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .enterEmail(email)
                .enterPassword(password)
                .enterConfirmPassword(password)
                .submitRegistration()
                .checkRegistrationCompleted();

        return this;
    }

    @Step("Проверка открытия страницы регистрации")
    public WsRegistrationPage verifyRegistrationOpened() {
        pageTitle.shouldHave(text("Register"));

        return this;
    }

    @Step("Клик на чекбокс выбора пола - мужчина")
    public WsRegistrationPage selectMaleGenger() {
        maleGenderRadio.click();

        return this;
    }

    @Step("Ввод имени - {firstName}")
    public WsRegistrationPage enterFirstName(String firstName) {
        firstNameInput.setValue(firstName);

        return this;
    }

    @Step("Ввод фамилии - {lastName}")
    public WsRegistrationPage enterLastName(String lastName) {
        lastNameInput.setValue(lastName);

        return this;
    }

    @Step("Ввод email - {email}")
    public WsRegistrationPage enterEmail(String email) {
        emailInput.setValue(email);

        return this;
    }

    @Step("Ввод пароля - {password}")
    public WsRegistrationPage enterPassword(String password) {
        passwordInput.setValue(password);

        return this;
    }

    @Step("Ввод пароля повторно - {password}")
    public WsRegistrationPage enterConfirmPassword(String password) {
        confirmPasswordInput.setValue(password);

        return this;
    }

    @Step("Клик на подтверждение регистрации")
    public WsRegistrationPage submitRegistration() {
        submitRegistrationButton.click();

        return this;
    }

    @Step("Проверка появления текста об успешной регистрации")
    public WsRegistrationPage checkRegistrationCompleted() {
        resultText.shouldHave(text("Your registration completed"));

        return this;
    }

    @Step("Проверка залогиненного пользователя по email - {email}")
    public WsRegistrationPage checkUserLoggedIn(String email) {
        headerLinks.get(0).shouldHave(text(email));

        return this;
    }
}
