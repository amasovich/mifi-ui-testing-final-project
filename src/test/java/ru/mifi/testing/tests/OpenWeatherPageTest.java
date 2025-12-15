package ru.mifi.testing.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.mifi.testing.utils.DriverFactory;

public class OpenWeatherPageTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void shouldOpenYandexWeatherMainPage() {
        driver.get("https://yandex.ru/pogoda");

        String title = driver.getTitle();
        Assert.assertTrue(
                title.contains("Погода"),
                "Заголовок страницы не содержит слово 'Погода'"
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
