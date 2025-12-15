package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;
import ru.mifi.testing.web.pages.WeatherMainPage;

/**
 * Сценарий 2 — переход напрямую на страницу города
 * Проверка корректного открытия страницы погоды Москвы
 */
public class OpenCityWeatherPageTest extends BaseWebTest {

    @Test
    public void shouldOpenMoscowWeatherPage() {
        WeatherMainPage weatherMainPage = new WeatherMainPage(driver);

        // Переход напрямую по URL города (конфигурируемо)
        weatherMainPage.openPage(baseUrl + "/ru/moscow");

        Assert.assertTrue(
                weatherMainPage.getCurrentUrl().contains("/pogoda/ru/moscow"),
                "URL не соответствует странице Москвы"
        );

        Assert.assertEquals(
                weatherMainPage.getCurrentCity(),
                "Москва",
                "Текущий город отображается некорректно"
        );
    }
}
