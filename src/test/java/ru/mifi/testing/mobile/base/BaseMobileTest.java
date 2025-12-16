package ru.mifi.testing.mobile.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.mifi.testing.mobile.config.MobileTestConfig;

import java.net.URL;
import java.time.Duration;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    void setUp() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(MobileTestConfig.getPlatformName());
        options.setAutomationName(MobileTestConfig.getAutomationName());
        options.setDeviceName(MobileTestConfig.getDeviceName());
        options.setPlatformVersion(MobileTestConfig.getPlatformVersion());

        options.setAppPackage(MobileTestConfig.getAppPackage());
        options.setAppActivity(MobileTestConfig.getAppActivity());

        options.setNoReset(MobileTestConfig.isNoReset());
        options.setAutoGrantPermissions(MobileTestConfig.isAutoGrantPermissions());
        options.setNewCommandTimeout(Duration.ofSeconds(
                MobileTestConfig.getNewCommandTimeout()
        ));

        driver = new AndroidDriver(
                new URL(MobileTestConfig.getAppiumServerUrl()),
                options
        );

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
