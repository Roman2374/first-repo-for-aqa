package ru.bulgakov.webshop.test;

import io.qameta.allure.*;
import net.datafaker.Faker;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import ru.bulgakov.webshop.TestBase;
import ru.bulgakov.webshop.pages.WsWelcomePage;

import java.util.concurrent.TimeUnit;

import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static ru.bulgakov.webshop.TestBase.TIMEOUT_DEFAULT;


public class RegistrationTest extends TestBase {

    private static final Faker faker = new Faker();

    @Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)
    @Test
    @DisplayName("Успешная регистрация")
    @Owner("Roman")
    @Tags({@Tag("UI"), @Tag("positive"), @Tag("registration")})
    @Severity(CRITICAL)
    @Epic("Авторизация")
    @Feature("Регистрация")
    @Story("Регистрация нового пользователя")
    @Link(name = "TASK-120", url = "https://zephyr.com/")
    @Description("Создаем нового пользователя со случайными данными через интерфейс")
    void registrationTest() {
        String password = faker.harryPotter().character() + faker.number().positive();
        String email = faker.internet().emailAddress();

        open("https://demowebshop.tricentis.com/", WsWelcomePage.class)
                .openRegistration()
                .verifyRegistrationOpened()
                .selectMaleGenger()
                .enterFirstName(faker.name().firstName())
                .enterLastName(faker.name().lastName())
                .enterEmail(email)
                .enterPassword(password)
                .enterConfirmPassword(password)
                .submitRegistration()
                .checkRegistrationCompleted()
                .checkUserLoggedIn(email);
    }
}
