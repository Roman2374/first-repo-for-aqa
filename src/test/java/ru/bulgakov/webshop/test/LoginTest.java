package ru.bulgakov.webshop.test;

import com.codeborne.selenide.Selenide;
import net.datafaker.Faker;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import ru.bulgakov.webshop.TestBase;
import ru.bulgakov.webshop.pages.WsRegistrationPage;
import ru.bulgakov.webshop.pages.WsWelcomePage;


import java.util.concurrent.TimeUnit;

import static com.codeborne.selenide.Selenide.open;
import static ru.bulgakov.webshop.config.Config.WEB_REGISTRATION_URL;
import static ru.bulgakov.webshop.config.Config.WEB_SHOP_URL;

public class LoginTest extends TestBase {

    private static final Faker faker = new Faker();
    private String password;
    private String email;

    @BeforeEach
    void beforeEach() {
        password = faker.harryPotter().character() + faker.number().positive();
        email = faker.internet().emailAddress();

        open(WEB_REGISTRATION_URL, WsRegistrationPage.class)
                .register(
                        faker.name().firstName(),
                        faker.name().lastName(),
                        email,
                        password)
                .checkUserLoggedIn(email);

        Selenide.clearBrowserCookies();
    }

    @Timeout(value = 30, unit = TimeUnit.SECONDS)
    @Test
    @Tag("login")
    @Tag("positive")
    @DisplayName("Успешный логин")
    void successLoginTest() {
        open(WEB_SHOP_URL, WsWelcomePage.class)
                .openLogin()
                .verifyLoginOpened()
                .enterEmail(email)
                .enterPassword(password)
                .clickOnRememberMe()
                .submitLogin()
                .checkUserLoggedIn(email);
    }

    @Timeout(value = 30, unit = TimeUnit.SECONDS)
    @ParameterizedTest
    @Tag("login")
    @Tag("negative")
    @DisplayName("Логин - некорректные email")
    @CsvFileSource(resources = "/email.csv")
    void invalidEmailLoginTest(String email) {
        open(WEB_SHOP_URL, WsWelcomePage.class)
                .openLogin()
                .verifyLoginOpened()
                .enterEmail(email)
                .enterPassword(password)
                .verifyEmailValidationErrorAppear()
                .submitLogin();
    }
}