package ru.bulgakov.webshop.test;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;

import ru.bulgakov.webshop.TestBase;
import ru.bulgakov.webshop.pages.WsOwnCheapComputerPage;
import ru.bulgakov.webshop.pages.WsWelcomePage;
import ru.bulgakov.webshop.steps.AuthSteps;

import java.util.concurrent.TimeUnit;

import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static ru.bulgakov.webshop.TestBase.TIMEOUT_DEFAULT;
import static ru.bulgakov.webshop.config.Config.WEB_SHOP_URL;
import static ru.bulgakov.webshop.pages.WsWelcomePage.WEB_TOPMENU_COMPUTERS;

public class CartTest extends TestBase {

    private final AuthSteps authSteps = new AuthSteps();

    @BeforeEach
    void beforeEach() {
        authSteps.registerNewUser();
    }

    @Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)
    @Test
    @DisplayName("Добавление дешевого ПК в корзину с параметрами")
    @Owner("Roman")
    @Tags({@Tag("UI"), @Tag("positive"), @Tag("cart")})
    @Severity(CRITICAL)
    @Epic("Корзина")
    @Feature("Добавление в корзину")
    @Story("Успешное добавление дешевого ПК в корзину")
    @Link(name = "TASK-122", url = "https://zephyr.com/")
    @Description("Добавление дешевого ПК в корзину: 2 процессор, 2 ОЗУ, 2 HDD, 2 пк в корзине")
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
    @Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)
    @Test
    @DisplayName("Очень важный тест")
    @Owner("Roman")
    @Tags({@Tag("UI"), @Tag("positive"), @Tag("cart")})
    @Severity(CRITICAL)
    @Story("Проверка кое-чего ОЧЕНЬ важного")
    @Link(name = "TASK-1337", url = "https://zephyr.com/")
    @Description("Уверенное описание невероятно важной проверки для очень важного проекта")
    void top1test() {
        // нереально важный код
    }
    // т.к. тут большое потенциальное покрытие из-за вариций выбора всех комплектующих, то можно наспамить еще кучу тестов
}
