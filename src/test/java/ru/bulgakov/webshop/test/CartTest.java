package ru.bulgakov.webshop.test;

import org.junit.jupiter.api.*;

import ru.bulgakov.webshop.TestBase;
import ru.bulgakov.webshop.pages.WsOwnCheapComputerPage;
import ru.bulgakov.webshop.pages.WsWelcomePage;
import ru.bulgakov.webshop.steps.AuthSteps;

import java.util.concurrent.TimeUnit;

import static com.codeborne.selenide.Selenide.open;
import static ru.bulgakov.webshop.config.Config.WEB_SHOP_URL;
import static ru.bulgakov.webshop.pages.WsWelcomePage.WEB_TOPMENU_COMPUTERS;

public class CartTest extends TestBase {

    private final AuthSteps authSteps = new AuthSteps();

    @BeforeEach
    void beforeEach() {
        authSteps.registerNewUser();
    }

    @Timeout(value = 30, unit = TimeUnit.SECONDS)
    @Test
    @Tag("positive")
    @Tag("card")
    @DisplayName("Добавление дешевого ПК в корзину: 2 процессор, 2 ОЗУ, 2 HDD, 2 пк в корзине")
    void addItemToCardTest() {
        WsOwnCheapComputerPage productPage =
                open(WEB_SHOP_URL, WsWelcomePage.class)
                        .hoverOnTopMenuElements(WEB_TOPMENU_COMPUTERS)
                        .clickOnDesktopInPopup()
                        .clickOnBuildOwnCheapComputer()
                        .selectProcessorAndGetPrice(1)
                        .setQuantityComputersToBuy(1)
                        .selectRamAndGetPrice(1)
                        .selectHDDAndGetPrice(1);

        String expectedName = productPage.getNameOfProduct();
        String expectedPrice = productPage.getPriceOfProduct();
        String expectedQuantity = productPage.getQuantityOfProduct();
        double totalPriceOfAllPCComponents = productPage.getTotalPrice();

        productPage
                .clickOnAddToCart()
                .barNotificationIsVisible()
                .checkItemQuantityInHeader()
                .clickOnShoppingCartInHeader()
                .checkAccordanceNameOfProduct(expectedName)
                .checkAccordanceQuantityOfProduct(expectedQuantity)
                .checkProductSubTotalPrice(expectedPrice, expectedQuantity, totalPriceOfAllPCComponents);
    }

    @Disabled("Выключили по фану")
    @Timeout(value = 30, unit = TimeUnit.SECONDS)
    @Test
    @Tag("positive")
    @Tag("card")
    @DisplayName("Очень важный тест")
    void top1test() {

    }
    // т.к. тут большое потенциальное покрытие из-за вариций выбора всех комплектующих, то можно наспамить еще кучу тестов
}
