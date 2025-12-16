package ru.mifi.testing.mobile.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.mobile.base.BaseMobileTest;
import ru.mifi.testing.mobile.pages.MainPage;
import ru.mifi.testing.mobile.pages.SearchPage;

public class SearchTest extends BaseMobileTest {

    @Test
    public void shouldSearchArticle() {

        MainPage mainPage = new MainPage(driver, wait);
        SearchPage searchPage = new SearchPage(driver);

        mainPage.skipOnboardingIfPresent();
        mainPage.openSearch();

        searchPage.enterQuery("Java");

        Assert.assertTrue(
                searchPage.hasResults(),
                "Результаты поиска не найдены"
        );
    }
}
