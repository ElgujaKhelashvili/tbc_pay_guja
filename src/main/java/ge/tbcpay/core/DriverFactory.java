package ge.tbcpay.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Locale;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(DriverFactory.class);

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
                log.debug("WebDriver quit successfully");
            } catch (Exception e) {
                log.warn("Error quitting WebDriver: {}", e.toString());
            } finally {
                DRIVER.remove();
            }
        }
    }

    public static void initDriver(String browser, boolean headless, String gridUrl, String browserVersion, String windowSize) {
        browser = browser == null ? "chrome" : browser.toLowerCase(Locale.ROOT);
        WebDriver driver;

        boolean useGrid = gridUrl != null && !gridUrl.isBlank();
        log.info("Initializing WebDriver: browser={}, headless={}, version={}, grid={}{}", 
                browser, headless, browserVersion, useGrid, useGrid ? " (" + gridUrl + ")" : "");
        
        switch (browser) {
            case "firefox": {
                FirefoxOptions options = createFirefoxOptions(headless, browserVersion);
                if (useGrid) {
                    driver = new RemoteWebDriver(toUrl(gridUrl), options);
                } else {
                    setupFirefoxDriver(browserVersion);
                    driver = new FirefoxDriver(options);
                }
                break;
            }
            case "safari": {
                SafariOptions options = new SafariOptions();
                if (useGrid) {
                    driver = new RemoteWebDriver(toUrl(gridUrl), options);
                } else {
                    driver = new SafariDriver(options);
                }
                break;
            }
            case "edge": {
                EdgeOptions options = createEdgeOptions(headless, browserVersion);
                if (useGrid) {
                    driver = new RemoteWebDriver(toUrl(gridUrl), options);
                } else {
                    setupEdgeDriver(browserVersion);
                    driver = new EdgeDriver(options);
                }
                break;
            }
            case "chrome":
            default: {
                ChromeOptions options = createChromeOptions(headless, browserVersion, windowSize);
                if (useGrid) {
                    driver = new RemoteWebDriver(toUrl(gridUrl), options);
                } else {
                    setupChromeDriver(browserVersion);
                    driver = new ChromeDriver(options);
                }
            }
        }
        
        configureDriverTimeouts(driver);
        configureDriverWindow(driver, windowSize);
        DRIVER.set(driver);
        log.debug("WebDriver initialized with configuration: headless={}, version={}, windowSize={}", 
                headless, browserVersion, windowSize);
    }

    private static ChromeOptions createChromeOptions(boolean headless, String browserVersion, String windowSize) {
        ChromeOptions options = new ChromeOptions();
        
        if (headless) {
            options.addArguments("--headless=new");
        }
        
        if (browserVersion != null && !browserVersion.equals("latest")) {
            options.setBrowserVersion(browserVersion);
        }
        
        // Set window size
        if (windowSize != null && !windowSize.isEmpty()) {
            options.addArguments("--window-size=" + windowSize);
        } else {
            options.addArguments("--window-size=1920,1080");
        }
        
        // Performance and stability options
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        // Security options
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");
        
        return options;
    }

    private static FirefoxOptions createFirefoxOptions(boolean headless, String browserVersion) {
        FirefoxOptions options = new FirefoxOptions();
        
        if (headless) {
            options.addArguments("-headless");
        }
        
        if (browserVersion != null && !browserVersion.equals("latest")) {
            options.setBrowserVersion(browserVersion);
        }
        
        // Performance options
        options.addArguments("--width=1920");
        options.addArguments("--height=1080");
        
        return options;
    }

    private static EdgeOptions createEdgeOptions(boolean headless, String browserVersion) {
        EdgeOptions options = new EdgeOptions();
        
        if (headless) {
            options.addArguments("--headless");
        }
        
        if (browserVersion != null && !browserVersion.equals("latest")) {
            options.setBrowserVersion(browserVersion);
        }
        
        // Performance options
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        
        return options;
    }

    private static void setupChromeDriver(String browserVersion) {
        if (browserVersion != null && !browserVersion.equals("latest")) {
            WebDriverManager.chromedriver().browserVersion(browserVersion).setup();
        } else {
            WebDriverManager.chromedriver().setup();
        }
    }

    private static void setupFirefoxDriver(String browserVersion) {
        if (browserVersion != null && !browserVersion.equals("latest")) {
            WebDriverManager.firefoxdriver().browserVersion(browserVersion).setup();
        } else {
            WebDriverManager.firefoxdriver().setup();
        }
    }

    private static void setupEdgeDriver(String browserVersion) {
        if (browserVersion != null && !browserVersion.equals("latest")) {
            WebDriverManager.edgedriver().browserVersion(browserVersion).setup();
        } else {
            WebDriverManager.edgedriver().setup();
        }
    }

    private static void configureDriverTimeouts(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
    }

    private static void configureDriverWindow(WebDriver driver, String windowSize) {
        if (windowSize != null && !windowSize.isEmpty()) {
            String[] dimensions = windowSize.split("x");
            if (dimensions.length == 2) {
                try {
                    int width = Integer.parseInt(dimensions[0]);
                    int height = Integer.parseInt(dimensions[1]);
                    driver.manage().window().setSize(new org.openqa.selenium.Dimension(width, height));
                } catch (NumberFormatException e) {
                    log.warn("Invalid window size format: {}. Using maximize instead.", windowSize);
                    driver.manage().window().maximize();
                }
            } else {
                driver.manage().window().maximize();
            }
        } else {
            driver.manage().window().maximize();
        }
    }

    private static URL toUrl(String url) {
        try {
            return new URL(url);
        } catch (MalformedURLException e) {
            log.error("Invalid gridUrl: {}", url);
            throw new IllegalArgumentException("Invalid gridUrl: " + url, e);
        }
    }
}
