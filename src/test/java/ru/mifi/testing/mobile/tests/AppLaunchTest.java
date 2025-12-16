package ru.mifi.testing.mobile.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.mifi.testing.mobile.base.BaseMobileTest;
import ru.mifi.testing.mobile.pages.MainPage;

public class AppLaunchTest extends BaseMobileTest {

    @Test
    public void shouldOpenMainScreen() {

        MainPage mainPage = new MainPage(driver, wait);
        mainPage.skipOnboardingIfPresent();

        Assert.assertTrue(
                mainPage.isOpened(),
                "Главный экран Wikipedia не открыт"
        );
    }
}
