package ru.bulgakov.webshop.config;

import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Config {
    public static final String WEB_SHOP_URL = "https://demowebshop.tricentis.com";

    public static final String WEB_REGISTRATION_URL = WEB_SHOP_URL + "/register";

    public static final String WEB_SHOP_LOGIN_URL = WEB_SHOP_URL + "/login";

    private static final WebDriverConfig config = ConfigFactory.create(WebDriverConfig.class, System.getProperties());

    public static WebDriverConfig getWebDriverConfig() {
        return config;
    }

    public static boolean isRemote() {
        return "remote".equals(System.getProperty("run"));
    }

    public static ChromeOptions getSelenoidChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.setCapability("browserVersion", config.browserVersion());

        Map<String, Object> selenoideOptions = new HashMap<>();
        selenoideOptions.put("name", config.selenoidName());
        selenoideOptions.put("sessionTimeout", config.selenoidSessionTimeout());
        selenoideOptions.put("env", config.selenoidEnv());
        selenoideOptions.put("labels", parseLabels(config.selenoidLabel()));
        selenoideOptions.put("enableVideo", config.enableVideo());
        selenoideOptions.put("enableVNC", config.enableVNC());

        options.setCapability("selenoid:options", selenoideOptions);

        return options;
    }

    private static Map<String, String> parseLabels(List<String> labels) {
        return labels.stream()
                .map(String::trim)
                .map(label -> label.split("=", 2))
                .collect(Collectors.toMap(parts -> parts[0], parts -> parts[1]));
    }
}
