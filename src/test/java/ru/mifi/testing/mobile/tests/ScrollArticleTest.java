package ru.mifi.testing.mobile.tests;

import org.testng.annotations.Test;
import ru.mifi.testing.mobile.base.BaseMobileTest;
import ru.mifi.testing.mobile.pages.ArticlePage;
import ru.mifi.testing.mobile.pages.MainPage;
import ru.mifi.testing.mobile.pages.SearchPage;

import static org.testng.Assert.assertTrue;

public class ScrollArticleTest extends BaseMobileTest {

    @Test
    void shouldScrollArticle() {

        MainPage mainPage = new MainPage(driver, wait);
        SearchPage searchPage = new SearchPage(driver);
        ArticlePage articlePage = new ArticlePage(driver, wait);

        mainPage.skipOnboardingIfPresent();
        mainPage.openSearch();

        searchPage.enterQuery("Java");
        searchPage.openFirstResult();

        articlePage.closePopupsIfPresent();

        String beforeScroll = driver.getPageSource();

        articlePage.scrollDown();

        String afterScroll = driver.getPageSource();

        assertTrue(
                !beforeScroll.equals(afterScroll),
                "Контент статьи не изменился после прокрутки"
        );
    }

}
