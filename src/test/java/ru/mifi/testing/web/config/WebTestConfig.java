package ru.mifi.testing.web.config;

import java.time.Duration;

public class WebTestConfig {

    public static final String BASE_URL =
            System.getProperty("base.url",
                    "https://yandex.ru/pogoda");

    public static final int TIMEOUT_SECONDS =
            Integer.parseInt(
                    System.getProperty("timeout.seconds", "10")
            );

    public static Duration timeout() {
        return Duration.ofSeconds(TIMEOUT_SECONDS);
    }
}
