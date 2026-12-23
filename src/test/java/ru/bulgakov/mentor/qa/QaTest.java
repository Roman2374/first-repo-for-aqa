package ru.bulgakov.mentor.qa;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import ru.bulgakov.mentor.pages.mentorPage.WelcomeMentorPage;
import ru.bulgakov.mentor.pages.mentorPage.WikipediaPage;
import ru.bulgakov.webshop.TestBase;

import java.util.concurrent.TimeUnit;

import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static ru.bulgakov.webshop.TestBase.TIMEOUT_DEFAULT;


public class QaTest extends TestBase {

    @Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)
    @Test
    @DisplayName("Цена обучения - 47 000 рублей")
    @Owner("Roman")
    @Tags({@Tag("UI"), @Tag("positive"), @Tag("mentor")})
    @Severity(CRITICAL)
    @Epic("Страница приобретения менторства")
    @Feature("Проверка цены менторства")
    @Story("Проверка цены на обучение")
    @Link(name = "TASK-123", url = "https://zephyr.com/")
    @Description("С главной страницы ментора переходим на страницу с информацией о стоимости обучения")
    void mentoringPriceShouldBe47000Test() {

        open("https://ivanbulgakovqa.ru/", WelcomeMentorPage.class)
                .clickOnPriceInHeader()
                .clickOnBuyMentorButton()
                .clickOnBuyMentorButtonInLightbox()
                .priceOfMentoring("₽ 47 000");
    }

    @Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)
    @Test
    @DisplayName("Страница Римской империи открывается")
    @Owner("Roman")
    @Tags({@Tag("UI"), @Tag("positive"), @Tag("wikipedia")})
    @Severity(CRITICAL)
    @Epic("Страницы wikipedia")
    @Feature("Открытие страниц wikipedia с главном страницы")
    @Story("Проверка открытия страницы Римской империи")
    @Link(name = "TASK-124", url = "https://zephyr.com/")
    @Description("Вводим в поиск на главной wikipedia и переходим на страницу Римской империи")
    void myFirstTest() {
        open("https://www.wikipedia.org/", WikipediaPage.class)
                .setValueInSearch("Рим")
                .clickOnElementInDropDown("Римская империя")
                .checkLoadingPage("Римская империя");
    }
}
