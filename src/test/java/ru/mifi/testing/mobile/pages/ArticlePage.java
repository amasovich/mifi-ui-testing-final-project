package ru.mifi.testing.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ArticlePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Заголовок статьи
    private final By articleTitle =
            By.id("org.wikipedia.alpha:id/view_page_title_text");

    // Контейнер статьи (для ожиданий)
    private final By articleContainer =
            By.id("org.wikipedia.alpha:id/page_contents_container");

    public ArticlePage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    /**
     * Проверка, что статья открыта
     */
    public boolean isOpened() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(articleContainer)
        ).isDisplayed();
    }

    /**
     * Получить заголовок статьи
     */
    public String getTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(articleTitle)
        ).getText();
    }

    /**
     * Прокрутка статьи вниз
     */
    public void scrollDown() {
        driver.pressKey(new KeyEvent(AndroidKey.PAGE_DOWN));
    }

    /**
     * Вернуться назад
     */
    public void goBack() {
        driver.navigate().back();
    }
}
