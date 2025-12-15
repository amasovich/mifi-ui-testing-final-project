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

        // 6. Проверяем основной блок погоды
        Assert.assertTrue(
                page.isCurrentWeatherBlockDisplayed(),
                "Блок текущей погоды не отображается"
        );

        // 7. Проверяем футтер
        Assert.assertTrue(
                page.isFooterDisplayed(),
                "Футтер страницы не отображается"
        );

        // 8. Проверяем SEO-блок в футтере
        Assert.assertTrue(
                page.isFooterSeoTextDisplayed(),
                "SEO-блок страницы не отображается"
        );

        // 9. Проверяем копирайт в футтере
        Assert.assertTrue(
                page.isFooterCopyrightDisplayed(),
                "Копирайт страницы не отображается"
        );
    }
}
