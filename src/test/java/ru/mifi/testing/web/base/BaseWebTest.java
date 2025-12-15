package ru.mifi.testing.web.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import ru.mifi.testing.web.config.WebTestConfig;

public abstract class BaseWebTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;

    @BeforeMethod
    public void setUp() {
        baseUrl = WebTestConfig.getBaseUrl();

        if ("chrome".equalsIgnoreCase(WebTestConfig.getBrowser())) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else {
            throw new IllegalArgumentException(
                    "Неподдерживаемый браузер: " + WebTestConfig.getBrowser()
            );
        }

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, WebTestConfig.getTimeout());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
