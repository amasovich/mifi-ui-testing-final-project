package ru.mifi.testing.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WeatherMainPage {

    private static final String MOSCOW_URL = "https://yandex.ru/pogoda/ru/moscow";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By currentCityLocator =
            By.cssSelector("p[class*='Suggest_label'] span");

    public WeatherMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openMoscowWeatherPage() {
        driver.get(MOSCOW_URL);
    }

    /**
     * Возвращает название текущего города из строки поиска.
     */
    public String getCurrentCity() {
        WebElement city = wait.until(
                ExpectedConditions.visibilityOfElementLocated(currentCityLocator)
        );
        return city.getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
