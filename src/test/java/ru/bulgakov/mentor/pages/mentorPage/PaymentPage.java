package ru.bulgakov.mentor.pages.mentorPage;

import com.codeborne.selenide.ElementsCollection;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;

public class PaymentPage {
    private final ElementsCollection prices = $$("div.tn-atom");

    @Step("Проверка соответствия цены на менторство")
    public PaymentPage priceOfMentoring(String price) {
        prices.findBy(text(price)).shouldBe(visible);

        return this;
    }

}
