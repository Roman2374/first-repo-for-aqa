package ru.bulgakov.mentor.pages.mentorPage;

import com.codeborne.selenide.ElementsCollection;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;

public class WelcomeMentorPage {
    private final ElementsCollection navButtonsInHeader = $$(".t-menu__list li");
    private final ElementsCollection prices = $$("div.tn-atom");

    @Step("Клик на цену в хедере")
    public WelcomeMentorPage clickOnPriceInHeader() {
        navButtonsInHeader.get(4).click();

        return this;
    }

    @Step("Проверка цены на менторство")
    public WelcomeMentorPage checkMentoringPrice(String price) {
        prices.findBy(text(price)).shouldBe(visible);

        return this;
    }

}
