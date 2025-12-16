package ru.mifi.testing.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By searchContainer =
            By.id("org.wikipedia.alpha:id/search_container");

    private final By skipButton =
            By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button");

    public MainPage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    /**
     * Пропуск онбординга (если есть)
     */
    public void skipOnboardingIfPresent() {
        if (!driver.findElements(skipButton).isEmpty()) {
            driver.findElement(skipButton).click();
        }
    }

    /**
     * Проверка, что главный экран открыт
     */
    public boolean isOpened() {
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(searchContainer)
        ).isDisplayed();
    }

    /**
     * Открыть поиск
     */
    public void openSearch() {
        wait.until(
                ExpectedConditions.presenceOfElementLocated(searchContainer)
        ).click();
    }
}
