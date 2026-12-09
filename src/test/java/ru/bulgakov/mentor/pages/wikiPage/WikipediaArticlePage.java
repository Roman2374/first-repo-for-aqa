package ru.bulgakov.mentor.pages.wikiPage;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.bulgakov.mentor.pages.BasePage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class WikipediaArticlePage extends BasePage {
    private final SelenideElement firstHeading = $("#firstHeading");

    @Step("Проверка соответствия текста в заголовке")
    public WikipediaArticlePage checkTitle(String expectedTitle) {
        firstHeading.shouldHave(text(expectedTitle));

        return this;
    }
}
