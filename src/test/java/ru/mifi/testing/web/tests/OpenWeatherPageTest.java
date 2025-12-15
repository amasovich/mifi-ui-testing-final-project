package ru.mifi.testing.web.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.web.base.BaseWebTest;

public class OpenWeatherPageTest extends BaseWebTest {

    @Test
    public void shouldOpenYandexWeatherMainPage() {
        driver.get(baseUrl);

        Assert.assertTrue(
                driver.getTitle().contains("Погода"),
                "Заголовок страницы не содержит слово 'Погода'"
        );
    }
}

