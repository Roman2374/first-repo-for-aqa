package ru.bulgakov.mentor.pages.mentorPage;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class WelcomeMentorPage {
    private final ElementsCollection navButtonsInHeader = $$(".t-menu__list li");
    private final SelenideElement buyMentorButton = $x("/html/body/div[1]/div[42]/div/div/div[32]/div/a");
    private final SelenideElement buyMentorButtonInLightbox = $(byText("Бегу оплачивать"));

    @Step("Клик на цену в хедере")
    public WelcomeMentorPage clickOnPriceInHeader() {
        navButtonsInHeader.get(4).click();

        return this;
    }

    @Step("Клик на покупку менторства")
    public WelcomeMentorPage clickOnBuyMentorButton() {
        buyMentorButton.click();

        return this;
    }

    @Step("Клик на покупку менторства в лайтбоксе")
    public PaymentPage clickOnBuyMentorButtonInLightbox() {
        buyMentorButtonInLightbox.click();
        sleep(2000);
        switchTo().window(1);

        return new PaymentPage();
    }

}
