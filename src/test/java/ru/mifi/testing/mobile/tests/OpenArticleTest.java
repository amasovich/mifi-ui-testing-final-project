package ru.mifi.testing.mobile.tests;

import org.junit.jupiter.api.Test;
import ru.mifi.testing.mobile.base.BaseMobileTest;
import ru.mifi.testing.mobile.pages.ArticlePage;
import ru.mifi.testing.mobile.pages.MainPage;
import ru.mifi.testing.mobile.pages.SearchPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OpenArticleTest extends BaseMobileTest {

    @Test
    void shouldOpenArticleAndCheckTitle() {

        var wait = new org.openqa.selenium.support.ui.WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        MainPage mainPage = new MainPage(driver, wait);
        SearchPage searchPage = new SearchPage(driver);
        ArticlePage articlePage = new ArticlePage(driver, wait);

        mainPage.skipOnboardingIfPresent();
        mainPage.openSearch();

        searchPage.enterSearchQuery("Java");
        searchPage.openFirstSearchResult();

        String actualTitle = articlePage.getArticleTitle();

        assertEquals(
                "Java",
                actualTitle,
                "Заголовок открытой статьи не совпадает с ожидаемым"
        );
    }
}
