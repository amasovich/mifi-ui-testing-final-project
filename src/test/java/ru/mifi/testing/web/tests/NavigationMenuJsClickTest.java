package ru.mifi.testing.web.tests;

import org.junit.jupiter.api.Disabled;
import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;
import ru.mifi.testing.web.pages.WeatherMainPage;

public class NavigationMenuJsClickTest extends BaseWebTest {

    /**
     * Демонстрационный тест.
     * JS-клик в SPA может быть нестабильным,
     * оставлен для сравнения подходов.
     */
    @Test(enabled = false)
    public void shouldOpenPrecipitationMapViaJsClick() {
        WeatherMainPage page = new WeatherMainPage(driver);

        // 1. Открываем базовую страницу погоды
        page.openPage(baseUrl + "/ru/moscow");

        // 2. Переходим через меню
        page.openPrecipitationMapViaJsClick();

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
