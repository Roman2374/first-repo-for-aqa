package ru.bulgakov.mentor.pages.mentorPage;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class PaymentPage {
    private final SelenideElement priceOfMentor = $("div.css-var-_R_db_ h3");

    @Step("Проверка соответствия цены на менторство")
    public PaymentPage priceOfMentoring(String price) {
        priceOfMentor.shouldHave(text(price));

        return this;
    }

}
