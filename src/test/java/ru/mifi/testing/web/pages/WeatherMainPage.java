package ru.mifi.testing.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object для страниц Яндекс.Погоды
 * (главная страница, страницы городов, навигация)
 */
public class WeatherMainPage {

    private final WebDriver driver;

    /* ===================== Constructor ===================== */

    public WeatherMainPage(WebDriver driver) {
        this.driver = driver;
    }

    /* ===================== Locators ===================== */

    // Поисковая строка
    private final By searchInput =
            By.xpath("//input[@type='search' and @aria-label='Найти город или район']");

    // Текущий город (плейсхолдер в строке поиска)
    private final By currentCityLabel =
            By.xpath("//span[contains(@class,'Suggest_placeholder')]");

    // Пункт меню "Карта осадков"
    private final By precipitationMapMenuItem =
            By.xpath("//a[@role='menuitem' and normalize-space()='Карта осадков']");

    // Левое навигационное меню
    private final By leftNavigationMenu =
            By.xpath("//nav");

    /* ===================== Open pages ===================== */

    /**
     * Открывает страницу по переданному URL
     * (используется для базового сценария и городов)
     */
    public void openPage(String url) {
        driver.get(url);
    }

    /* ===================== Navigation ===================== */

    /**
     * Переход через меню на страницу "Карта осадков"
     */
    public void openPrecipitationMap() {
        driver.findElement(precipitationMapMenuItem).click();
    }

    /* ===================== Search ===================== */

    /**
     * Поиск города через строку поиска
     *
     * @param cityName название города
     */
    public void searchCity(String cityName) {
        WebElement input = driver.findElement(searchInput);
        input.clear();
        input.sendKeys(cityName);
        input.sendKeys(Keys.ENTER);
    }

    /* ===================== Getters ===================== */

    /**
     * Текущий URL страницы
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Заголовок страницы (title)
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Название текущего города,
     * отображаемого в строке поиска
     */
    public String getCurrentCity() {
        return driver.findElement(currentCityLabel)
                .getText()
                .trim();
    }

    /**
     * Проверка отображения левого навигационного меню
     */
    public boolean isLeftMenuDisplayed() {
        return driver.findElement(leftNavigationMenu).isDisplayed();
    }
}
