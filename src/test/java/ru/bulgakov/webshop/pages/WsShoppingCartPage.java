package ru.bulgakov.webshop.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WsShoppingCartPage {

    private final SelenideElement nameProduct = $("a.product-name");
    private final SelenideElement inputWithQuantityOfProduct = $("input.qty-input");
    private final SelenideElement finalPrice = $("span.product-subtotal");

    @Step("Проверка соответствия названия продукта")
    public WsShoppingCartPage checkAccordanceNameOfProduct(String expectedName) {
        nameProduct.shouldHave(text(expectedName));

        return this;
    }

    @Step("Проверка соответствия количества продукта")
    public WsShoppingCartPage checkAccordanceQuantityOfProduct(String expectedQuantity) {
        String itemQuantityInCart = inputWithQuantityOfProduct.getAttribute("value");
        assertEquals(expectedQuantity, itemQuantityInCart);

        return this;
    }

    @Step("Проверка конечной цены продукта")
    public WsShoppingCartPage checkProductSubTotalPrice(String expectedPrice, String expectedQuantity, double totalPriceOfAllPCComponents) {
        finalPrice.shouldHave(text(String.valueOf((Float.parseFloat(expectedPrice) + totalPriceOfAllPCComponents) * Float.parseFloat(expectedQuantity))));

        return this;
    }
}
