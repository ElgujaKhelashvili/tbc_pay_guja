package ge.tbcpay;

import ge.tbcpay.config.FrameworkConfig;
import ge.tbcpay.core.DriverFactory;
import ge.tbcpay.pages.*;
import ge.tbcpay.util.TestDataManager;
import ge.tbcpay.util.PerformanceMonitor;
import io.qameta.allure.Attachment;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

public abstract class BaseTest {
    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);
    protected FrameworkConfig cfg;
    protected WebDriver driver;
    protected HomePage homePage;
    protected ResultPage resultPage;
    protected TBCServicePage servicePage;
    protected ServicePopupPage servicePopupPage;
    protected EcommercePaymentPage ecommercePaymentPage;
    protected TestDataManager testDataManager;
    protected PerformanceMonitor performanceMonitor;
    private Set<Cookie> savedCookies;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        try {
            cfg = ConfigFactory.create(FrameworkConfig.class, System.getProperties());
            
            // Propagate configurable log level to Logback
            System.setProperty("LOG_LEVEL", System.getProperty("LOG_LEVEL", cfg.logLevel()));
            
            // Initialize driver with enhanced configuration
            DriverFactory.initDriver(
                cfg.browser(), 
                cfg.headless(), 
                System.getProperty("gridUrl", cfg.gridUrl()),
                cfg.browserVersion(),
                cfg.windowSize()
            );
            
            driver = DriverFactory.getDriver();
            
            // Initialize utilities
            testDataManager = new TestDataManager(cfg);
            performanceMonitor = new PerformanceMonitor(cfg);

            // Initialize pages
            homePage = new HomePage(driver);
            resultPage = new ResultPage(driver);
            servicePage = new TBCServicePage(driver);
            servicePopupPage = new ServicePopupPage(driver);
            ecommercePaymentPage = new EcommercePaymentPage(driver);

            log.info("Test setup completed successfully for environment: {}", cfg.environment());
            
        } catch (Exception e) {
            log.error("Failed to setup test: {}", e.getMessage(), e);
            throw new RuntimeException("Test setup failed", e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if (cfg.screenshotOnFailure()) {
                attachScreenshot();
            }
            
            if (performanceMonitor != null) {
                performanceMonitor.recordTestEnd();
            }
            
            DriverFactory.quitDriver();
            log.info("Test teardown completed successfully");
            
        } catch (Exception e) {
            log.warn("Error during test teardown: {}", e.getMessage());
        }
    }

    @Attachment(value = "screenshot", type = "image/png")
    public byte[] attachScreenshot() {
        try {
            if (driver != null) {
                return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            }
        } catch (Exception e) {
            log.warn("Failed to capture screenshot: {}", e.getMessage());
        }
        return new byte[]{};
    }

    protected void saveCookies() {
        if (driver != null) {
            savedCookies = driver.manage().getCookies();
            log.debug("Saved {} cookies", savedCookies.size());
        }
    }

    protected void restoreCookies() {
        if (savedCookies != null && driver != null) {
            for (Cookie cookie : savedCookies) {
                try {
                    driver.manage().addCookie(cookie);
                } catch (Exception e) {
                    log.warn("Failed to restore cookie: {}", cookie.getName());
                }
            }
            log.debug("Restored {} cookies", savedCookies.size());
        }
    }

    protected void clearCookies() {
        if (driver != null) {
            driver.manage().deleteAllCookies();
            log.debug("Cleared all cookies");
        }
    }
}
