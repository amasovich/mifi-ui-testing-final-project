package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;
import ru.mifi.testing.web.pages.WeatherMainPage;

public class OpenCityWeatherPageTest extends BaseWebTest {

    @Test
    public void shouldOpenMoscowWeatherPage() {
        WeatherMainPage weatherMainPage = new WeatherMainPage(driver);

        weatherMainPage.openMoscowWeatherPage();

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
