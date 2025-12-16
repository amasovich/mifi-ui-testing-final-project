package ru.mifi.testing.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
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

    public SearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Ввод текста в поле поиска
     */
    public void enterSearchQuery(String query) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput))
                .sendKeys(query);
    }

    /**
     * Проверка, что результаты поиска отображаются
     */
    public boolean hasResults() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(searchResults))
                .isDisplayed();
    }

    /**
     * Открыть первый результат поиска
     */
    public void openFirstSearchResult() {
        List<WebElement> results = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(searchResults)
        );
        results.get(0).click();
    }
}
