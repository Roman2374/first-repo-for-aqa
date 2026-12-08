package ru.bulgakov.mentor.qa;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import ru.bulgakov.mentor.pages.WelcomeMentorPage;
import ru.bulgakov.mentor.pages.WikipediaPage;
import ru.bulgakov.webshop.TestBase;

import java.util.concurrent.TimeUnit;

import static com.codeborne.selenide.Selenide.open;


public class QaTest extends TestBase {

    @Timeout(value = 30, unit = TimeUnit.SECONDS)
    @Test
    @Tag("positive")
    @DisplayName("Цена обучения - 47 000 рублей")
    void mentoringPriceShouldBe47000Test() {

        open("https://ivanbulgakovqa.ru/", WelcomeMentorPage.class)
                .clickOnPriceInHeader()
                .clickOnBuyMentorButton()
                .clickOnBuyMentorButtonInLightbox()
                .priceOfMentoring("₽ 47 000");
    }

    @Timeout(value = 30, unit = TimeUnit.SECONDS)
    @Test
    @Tag("positive")
    @DisplayName("Страница Римской империи открывается")
    void myFirstTest() {
        open("https://www.wikipedia.org/", WikipediaPage.class)
                .setValueInSearch("Рим")
                .clickOnElementInDropDown("Римская империя")
                .checkLoadingPage("Римская империя");
    }
}
