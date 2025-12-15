package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;
import ru.mifi.testing.web.pages.WeatherMainPage;

/**
 * Сценарий 5 - UI-тесты главной страницы Яндекс.Погоды
 * Проверка наличия основных элементов интерфейса
 */
public class WeatherPageUiElementsTest extends BaseWebTest {

    @Test
    public void shouldDisplayMainUiElementsOnWeatherPage() {
        WeatherMainPage page = new WeatherMainPage(driver);

        // 1. Открываем главную страницу
        page.openPage(baseUrl);

        // 2. Проверяем title
        Assert.assertTrue(
                page.getPageTitle().contains("Погода"),
                "Заголовок страницы не содержит слово 'Погода'"
        );

        // 3. Проверяем строку поиска
        Assert.assertTrue(
                page.isSearchInputDisplayed(),
                "Строка поиска не отображается"
        );

        // 4. Проверяем текущий город
        Assert.assertTrue(
                page.isCurrentCityDisplayed(),
                "Текущий город не отображается"
        );

        // 5. Проверяем навигационное меню
        Assert.assertTrue(
                page.isHeaderNavigationMenuDisplayed(),
                "Верхнее навигационное меню не отображается"
        );

    }
}
