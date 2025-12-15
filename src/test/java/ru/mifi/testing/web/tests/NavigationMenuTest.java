package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;
import ru.mifi.testing.web.pages.WeatherMainPage;

/**
 * Сценарий 3 — навигация через меню
 * Проверка перехода на страницу "Карта осадков"
 */
public class NavigationMenuTest extends BaseWebTest {

    @Test
    public void shouldOpenPrecipitationMapFromMenu() {
        WeatherMainPage page = new WeatherMainPage(driver);

        // 1. Открываем базовую страницу погоды
        page.openPage(baseUrl + "/ru/moscow");

        // 2. Переходим через меню
        page.openPrecipitationMap();

        // 3. Проверки
        Assert.assertTrue(
                page.getCurrentUrl().contains("/maps/nowcast"),
                "URL не содержит путь карты осадков"
        );

        Assert.assertTrue(
                page.getPageTitle().contains("Карта осадков")
                        || page.getPageTitle().contains("Осадки"),
                "Заголовок страницы не соответствует карте осадков"
        );
    }
}
