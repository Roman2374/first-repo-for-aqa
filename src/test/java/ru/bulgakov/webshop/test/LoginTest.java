package ru.bulgakov.webshop.test;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.*;
import net.datafaker.Faker;


import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import ru.bulgakov.webshop.TestBase;
import ru.bulgakov.webshop.pages.WsLoginPage;
import ru.bulgakov.webshop.pages.WsRegistrationPage;
import ru.bulgakov.webshop.pages.WsWelcomePage;

import java.util.concurrent.TimeUnit;

import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static ru.bulgakov.webshop.TestBase.TIMEOUT_DEFAULT;
import static ru.bulgakov.webshop.config.Config.*;

public class LoginTest extends TestBase {

    private static final Faker faker = new Faker();
    private String password;
    private String email;

    @Nested
    public class PositiveTests {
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

        @Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)
        @Test
        @DisplayName("Успешный логин")
        @Owner("Roman")
        @Tags({@Tag("UI"), @Tag("positive"), @Tag("login")})
        @Severity(CRITICAL)
        @Epic("Авторизация")
        @Feature("Логин")
        @Story("Успешный логин")
        @Link(name = "TASK-125", url = "https://zephyr.com/")
        @Description("Логинимся с валидными данными через интерфейс")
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
    }

    @Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)
    @ParameterizedTest(name = "Авторизация с невалидным email: {0}")
    @Owner("Roman")
    @Tags({@Tag("UI"), @Tag("negative"), @Tag("login")})
    @Severity(CRITICAL)
    @Epic("Авторизация")
    @Feature("Логин")
    @Story("Ошибки при авторизации")
    @Link(name = "TASK-121", url = "https://zephyr.com/")
    @Description("Логинимся с невалидным email через интерфейс")
    @CsvFileSource(resources = "/email.csv")
    void invalidEmailLoginTest(String email) {
        open(WEB_SHOP_LOGIN_URL, WsLoginPage.class)
                .enterEmail(email)
                .enterPassword("password")
                .verifyEmailValidationErrorAppear()
                .submitLogin();
    }
}