package ru.mifi.testing.mobile.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.mifi.testing.mobile.base.BaseMobileTest;
import ru.mifi.testing.mobile.pages.MainPage;
import ru.mifi.testing.mobile.pages.SearchPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTest extends BaseMobileTest {

    @Test
    void shouldSearchArticleByQuery() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        MainPage mainPage = new MainPage(driver, wait);
        SearchPage searchPage = new SearchPage(driver);

        mainPage.skipOnboardingIfPresent();
        mainPage.openSearch();

        searchPage.enterSearchQuery("Java");

        assertTrue(
                searchPage.hasResults(),
                "Результаты поиска не отображаются"
        );
    }

}
