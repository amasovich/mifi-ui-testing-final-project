package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;
import ru.mifi.testing.web.pages.WeatherMainPage;

public class NavigationMenuTest extends BaseWebTest {

    @Test
    public void shouldOpenPrecipitationMapFromMenu() {
        WeatherMainPage page = new WeatherMainPage(driver);

        page.openPrecipitationMap();

        String currentUrl = page.getCurrentUrl();
        String title = page.getPageTitle();

        Assert.assertTrue(
                currentUrl.contains("/maps/nowcast"),
                "URL не содержит путь карты осадков"
        );

        Assert.assertTrue(
                title.contains("Карта осадков"),
                "Заголовок страницы не соответствует карте осадков"
        );
    }
}
