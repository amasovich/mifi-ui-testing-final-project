package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;
import ru.mifi.testing.web.pages.WeatherMainPage;

/**
 * Сценарий 1 — базовый
 * Проверка открытия главной страницы Яндекс.Погоды
 */
public class OpenWeatherPageTest extends BaseWebTest {

    @Test
    public void shouldOpenYandexWeatherMainPage() {
        WeatherMainPage weatherMainPage = new WeatherMainPage(driver);

        weatherMainPage.openPage(baseUrl);

        Assert.assertTrue(
                weatherMainPage.getPageTitle().contains("Погода"),
                "Заголовок страницы не содержит слово 'Погода'"
        );
    }
}
