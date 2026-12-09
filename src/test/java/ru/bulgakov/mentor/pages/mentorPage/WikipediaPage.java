package ru.bulgakov.mentor.pages.mentorPage;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WikipediaPage {
    private final SelenideElement searchInput = $("#searchInput");
    private final ElementsCollection dropdown = $$(".suggestions-dropdown a h3");
    private final SelenideElement firstHeading = $("#firstHeading");

    @Step("Установка значения в поиске")
    public WikipediaPage setValueInSearch(String searchValue) {
        searchInput.setValue(searchValue);

        return this;
    }

    @Step("Клик на элемент в дропдауне")
    public WikipediaPage clickOnElementInDropDown(String elementInDropDown) {
        dropdown.findBy(text(elementInDropDown)).click();

        return this;
    }

    @Step("Проверка заголовка открытой страницы")
    public WikipediaPage checkLoadingPage(String firtsHeading) {
        firstHeading.shouldHave(text(firtsHeading));

        return this;
    }
}


