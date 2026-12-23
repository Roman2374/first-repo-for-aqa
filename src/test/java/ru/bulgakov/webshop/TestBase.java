package ru.bulgakov.webshop;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import ru.bulgakov.webshop.config.Config;
import ru.bulgakov.webshop.config.WebDriverConfig;
import ru.bulgakov.webshop.util.AttachManager;

import static ru.bulgakov.webshop.config.Config.getSelenoidChromeOptions;
import static ru.bulgakov.webshop.config.Config.getWebDriverConfig;

public class TestBase {

    public static final int TIMEOUT_DEFAULT = 60;

    private static final WebDriverConfig config = getWebDriverConfig();

    @BeforeAll
    static void setUp() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
        Configuration.browserSize = config.browserSize();
        Configuration.browser = config.browser();

        if (Config.isRemote()) {
            Configuration.remote = "https://" + config.selenoidUser() + ":" + config.selenoidPassword()
                    + "@" + config.selenoidUrl() + "/wd/hub";
            Configuration.browserCapabilities = getSelenoidChromeOptions();
        }
    }

    @AfterEach
    void clearBrowser() {
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();

        AttachManager.takeScreenshot();
        AttachManager.pageSource();
        AttachManager.browserConsoleLogs();
        AttachManager.addVideoIfRemote();
    }
}
