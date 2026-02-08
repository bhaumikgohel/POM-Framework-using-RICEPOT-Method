package com.crm.tests;

import com.crm.utils.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
    protected ConfigReader config;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {
        try {
            logger.info("Initializing ThreadLocal WebDriver");
            config = new ConfigReader();
            
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            
            WebDriver driver = new ChromeDriver(options);
            tlDriver.set(driver);
            
            getDriver().manage().window().maximize();
            getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(config.getProperty("timeout"))));
            
            String url = config.getProperty("url");
            logger.info("Navigating to: " + url + " on Thread: " + Thread.currentThread().getId());
            getDriver().get(url);
        } catch (Exception e) {
            logger.error("Base Setup failed: " + e.getMessage());
            throw new RuntimeException("Base Setup failed: " + e.getMessage());
        }
    }

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    @AfterMethod
    public void tearDown() {
        try {
            logger.info("Closing WebDriver on Thread: " + Thread.currentThread().getId());
            if (getDriver() != null) {
                getDriver().quit();
                tlDriver.remove();
            }
        } catch (Exception e) {
            logger.error("Base Teardown failed: " + e.getMessage());
        }
    }
}
