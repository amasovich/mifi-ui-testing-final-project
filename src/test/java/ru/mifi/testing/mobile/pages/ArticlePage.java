package ru.mifi.testing.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class ArticlePage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Заголовок статьи
    private final By articleTitle =
            By.id("org.wikipedia.alpha:id/view_page_title_text");

    // Контейнер статьи (для ожиданий)
    private final By articleContainer =
            By.id("org.wikipedia.alpha:id/page_contents_container");

    private final By gamesPopupCloseButton =
            By.xpath("//*[@content-desc='Close']");

    public ArticlePage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void closePopupsAndActivateArticle() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait
                    .until(ExpectedConditions.elementToBeClickable(gamesPopupCloseButton))
                    .click();
        } catch (Exception ignored) {}

        // 👇 КЛЮЧЕВОЙ МОМЕНТ
        // Активируем экран статьи
        driver.executeScript("mobile: swipeGesture", Map.of(
                "direction", "down",
                "percent", 0.2
        ));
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
//    public String getArticleTitle() {
//        closePopupsAndActivateArticle();
//
//        return wait
//                .until(ExpectedConditions.presenceOfElementLocated(articleTitle))
//                .getText();
//    }

    public String getArticleTitle() {

        // 1. Закрываем все onboarding'и
        new MainPage(driver, wait).skipOnboardingIfPresent();

        // 2. Активируем статью
        activateArticleView();

        // 3. Проверяем, что статья реально открылась
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(articleTitle)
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

    private void activateArticleView() {
        Map<String, Object> swipeArgs = new HashMap<>();
        swipeArgs.put("left", 0);
        swipeArgs.put("top", 400);
        swipeArgs.put("width", 1080);
        swipeArgs.put("height", 1200);
        swipeArgs.put("direction", "down");
        swipeArgs.put("percent", 0.2);

        driver.executeScript("mobile: swipeGesture", swipeArgs);
    }

}
