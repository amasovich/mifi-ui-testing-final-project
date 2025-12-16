package ru.mifi.testing.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MainPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Локаторы главного экрана
    private final By searchContainer =
            By.id("org.wikipedia.alpha:id/search_container");

    private final By searchHint =
            By.id("org.wikipedia.alpha:id/search_src_text");

    private final By skipButton =
            By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button");


    public MainPage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

//    public void skipOnboardingIfPresent() {
//        List<WebElement> skipButtons = driver.findElements(skipButton);
//
//        if (!skipButtons.isEmpty()) {
//            skipButtons.get(0).click();
//        }
//    }

    public void skipOnboardingIfPresent() {

        // Popup "Got it"
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions
                            .elementToBeClickable(By.xpath("//*[@text='Got it']")))
                    .click();
        } catch (Exception ignored) {}

        // Feature popup (крестик)
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions
                            .elementToBeClickable(By.xpath("//*[@content-desc='Close']")))
                    .click();
        } catch (Exception ignored) {}
    }


    /**
     * Проверка, что главный экран Wikipedia открыт
     */
    public boolean isOpened() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchContainer)
        ).isDisplayed();
    }

    /**
     * Нажать на строку поиска
     */
    public void openSearch() {
        wait.until(
                ExpectedConditions.elementToBeClickable(searchContainer)
        ).click();
    }

    /**
     * Проверка, что поле поиска отображается
     */
    public boolean isSearchHintVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchHint)
        ).isDisplayed();
    }
}
