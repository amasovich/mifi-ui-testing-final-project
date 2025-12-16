package ru.mifi.testing.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class SearchPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Поле ввода поиска
    private final By searchInput =
            By.id("org.wikipedia.alpha:id/search_src_text");

    // Результаты поиска
    private final By searchResults =
            By.id("org.wikipedia.alpha:id/page_list_item_title");

    public SearchPage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    /**
     * Ввод текста в строку поиска
     */
    public void searchFor(String text) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        );
        input.clear();
        input.sendKeys(text);
    }

    /**
     * Проверка, что результаты поиска появились
     */
    public boolean hasResults() {
        List<WebElement> results = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(searchResults)
        );
        return !results.isEmpty();
    }

    /**
     * Открыть первый результат поиска
     */
    public void openFirstResult() {
        List<WebElement> results = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(searchResults)
        );
        results.get(0).click();
    }
}
