package ru.bulgakov.webshop.config;

import org.aeonbits.owner.Config;

import java.util.List;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "classpath:config/${run}.properties"
})
public interface WebDriverConfig extends Config {

    @DefaultValue("chrome")
    String browser();

    @DefaultValue("152.0")
    String browserVersion();

    @DefaultValue("1920x1080")
    String browserSize();

    String selenoidUrl();

    String selenoidUser();

    String selenoidPassword();

    @DefaultValue("rom4ik test MONSTER")
    String selenoidName();

    @DefaultValue("20m")
    String selenoidSessionTimeout();

    @DefaultValue("false")
    boolean enableVideo();

    @DefaultValue("false")
    boolean enableVNC();

    @DefaultValue("TZ=UTC")
    List<String> selenoidEnv();

    @DefaultValue("manual=true")
    List<String> selenoidLabel();
}
