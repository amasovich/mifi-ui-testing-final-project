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

    private final By searchInput =
            By.id("org.wikipedia.alpha:id/search_src_text");

    private final By searchResults =
            By.id("org.wikipedia.alpha:id/page_list_item_title");

    public SearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void enterQuery(String query) {
        wait.until(ExpectedConditions.presenceOfElementLocated(searchInput))
                .sendKeys(query);
    }

    public List<WebElement> getResults() {
        wait.until(ExpectedConditions.presenceOfElementLocated(searchResults));
        return driver.findElements(searchResults);
    }

    public boolean hasResults() {
        return !getResults().isEmpty();
    }

    public void openFirstResult() {
        getResults().get(0).click();
    }
}
