package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;
import ru.mifi.testing.web.pages.WeatherMainPage;

/**
 * Сценарий 4 — поиск города через форму
 * Проверка, что поиск города приводит к отображению корректной страницы
 */
public class CitySearchViaFormTest extends BaseWebTest {

    // Отключён из-за нестабильного SPA-suggest Яндекс.Погоды
    // Сценарий оставлен для демонстрации пользовательского флоу
    @Test(enabled = false)
    public void shouldOpenSaintPetersburgWeatherViaSearch() {
        WeatherMainPage page = new WeatherMainPage(driver);

        // 1. Открываем главную страницу
        page.openPage(baseUrl);

        // 2. Ищем город
        page.searchCity("Санкт-Петербург");

        // 3. Проверяем URL
        Assert.assertTrue(
                page.getCurrentUrl().contains("/pogoda/ru/saint-petersburg"),
                "URL не содержит страницу Санкт-Петербурга"
        );

        // 4. Проверяем отображаемый город
        Assert.assertEquals(
                page.getCurrentCity(),
                "Санкт-Петербург",
                "На странице отображается неверный город"
        );
    }
}
