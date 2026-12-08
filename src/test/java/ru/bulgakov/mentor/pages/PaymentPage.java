package ru.bulgakov.mentor.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class PaymentPage {
    private final SelenideElement priceOfMentor = $("div.css-u6izyw h3");

    public PaymentPage priceOfMentoring(String price) {
        priceOfMentor.shouldHave(text(price));

        return this;
    }

}
