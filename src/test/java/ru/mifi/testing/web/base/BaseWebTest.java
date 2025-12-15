package ru.mifi.testing.web.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public abstract class BaseWebTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;

    @BeforeMethod
    public void setUp() {
        Properties properties = new Properties();

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("web-test.properties")) {

            if (input == null) {
                throw new RuntimeException("Файл web-test.properties не найден");
            }
            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки web-test.properties", e);
        }

        baseUrl = properties.getProperty("base.url");
        String browser = properties.getProperty("browser");
        int timeoutSeconds = Integer.parseInt(
                properties.getProperty("timeout.seconds", "10")
        );

        if ("chrome".equalsIgnoreCase(browser)) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else {
            throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }

        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
