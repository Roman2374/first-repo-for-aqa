package ru.bulgakov.webshop.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WsOwnCheapComputerPage {

    String itemQuantityResult;
    double totalPrice = 0.0;

    private final ElementsCollection collectionProcessorForPC = $$("dt").findBy(text("Processor")).sibling(0).$$("li input");
    private final ElementsCollection collectionRamForPC = $$("dt").findBy(text("RAM")).sibling(0).$$("li input");
    private final ElementsCollection collectionHDDForPC = $$("dt").findBy(text("HDD")).sibling(0).$$("li input");
    private final ElementsCollection collectionSoftwareForPC = $$("dt").findBy(text("Software")).sibling(0).$$("li input");
    private final SelenideElement addToCartButton = $("input.add-to-cart-button");
    private final SelenideElement barNotification = $("div.bar-notification.success");
    private final SelenideElement buttonShoppingCartInHeader = $("span.cart-qty");
    private final SelenideElement inputForSelectQuantityPCtoBuy = $("input.qty-input");
    private final SelenideElement linkForClickOnShoppingCart = $("a.ico-cart");
    private final SelenideElement inputWithPrice = $("[itemprop=price]");
    private final SelenideElement nameOfPC = $("[itemprop=name]");

    @Step("Выбор процессора и получения цены за доплату (если возможно)")
    public WsOwnCheapComputerPage selectProcessorAndGetPrice(int index) {
        collectionProcessorForPC.get(index).click();

        String priceProcessor = collectionProcessorForPC.get(index).sibling(0).getText();

        if (priceProcessor.contains("+")) {
            String[] parts = priceProcessor.split("\\+");

            totalPrice += Double.parseDouble(parts[1].replaceAll("[^0-9.]", ""));
        }

        return this;
    }

    @Step("Выбор ОЗУ и получения цены за доплату (если возможно)")
    public WsOwnCheapComputerPage selectRamAndGetPrice(int index) {
        collectionRamForPC.get(index).click();

        String priceRam = collectionRamForPC.get(index).sibling(0).getText();

        if (priceRam.contains("+")) {
            String[] parts = priceRam.split("\\+");

            totalPrice += Double.parseDouble(parts[1].replaceAll("[^0-9.]", ""));
        }

        return this;
    }

    @Step("Выбор HDD и получения цены за доплату (если возможно)")
    public WsOwnCheapComputerPage selectHDDAndGetPrice(int index) {
        collectionHDDForPC.get(index).click();

        String priceHDD = collectionHDDForPC.get(index).sibling(0).getText();

        if (priceHDD.contains("+")) {
            String[] parts = priceHDD.split("\\+");

            totalPrice += Double.parseDouble(parts[1].replaceAll("[^0-9.]", ""));
        }

        return this;
    }

    @Step("Выбор доп. ПО и получения цены за доплату (если возможно)")
    public WsOwnCheapComputerPage selectSoftwareAndGetPrice(int index) {
        collectionSoftwareForPC.get(index).click();

        String priceSoftware = collectionSoftwareForPC.get(index).sibling(0).getText();

        if (priceSoftware.contains("+")) {
            String[] parts = priceSoftware.split("\\+");

            totalPrice += Double.parseDouble(parts[1].replaceAll("[^0-9.]", ""));
        }

        return this;
    }

    @Step("Установка количество покупаемых ПК")
    public WsOwnCheapComputerPage setQuantityComputersToBuy(int itemQuantity) {
        inputForSelectQuantityPCtoBuy.setValue(String.valueOf(itemQuantity));

        itemQuantityResult = String.valueOf(itemQuantity);

        return this;
    }

    @Step("Клик на добавление в корзину")
    public WsOwnCheapComputerPage clickOnAddToCart() {
        addToCartButton.click();

        return this;
    }

    @Step("Проверка видимиости дропдауна с инфо о добавлении в корзину")
    public WsOwnCheapComputerPage barNotificationIsVisible() {
        barNotification.shouldBe(visible);

        return this;
    }

    @Step("Получение цены продукта")
    public String getPriceOfProduct() {

        return inputWithPrice.getText();
    }

    @Step("Получение название продукта")
    public String getNameOfProduct() {

        return nameOfPC.getText();
    }

    @Step("Установка количества покупки ПК")
    public String getQuantityOfProduct() {

        return inputForSelectQuantityPCtoBuy.getAttribute("value");
    }

    // по хорошему наверное методы ниже вынести в WsWelcomePage, как общие методы хедера, но как это реализовать я пока не придумал
    @Step("Проверка в хедере количества товаров в корзине")
    public WsOwnCheapComputerPage checkItemQuantityInHeader() {
        buttonShoppingCartInHeader.shouldHave(text("(" + itemQuantityResult + ")"));

        return this;
    }

    @Step("Клик на корзину в хедере")
    public WsShoppingCartPage clickOnShoppingCartInHeader() {
        linkForClickOnShoppingCart.click();

        return new WsShoppingCartPage();
    }

    @Step("Получение конечной цены")
    public double getTotalPrice() {
        return totalPrice;
    }
}
