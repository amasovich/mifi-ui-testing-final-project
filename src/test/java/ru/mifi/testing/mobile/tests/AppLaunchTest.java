package ru.mifi.testing.mobile.tests;

import org.junit.jupiter.api.Test;
import ru.mifi.testing.mobile.base.BaseMobileTest;
import ru.mifi.testing.mobile.pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppLaunchTest extends BaseMobileTest {

    @Test
    void shouldOpenWikipediaMainScreen() {

        MainPage mainPage = new MainPage(driver, wait);

        mainPage.skipOnboardingIfPresent();

        assertTrue(
                mainPage.isOpened(),
                "Главный экран Wikipedia не отображается после запуска приложения"
        );
    }
}
