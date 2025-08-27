package ge.tbcpay.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Sources;
import org.aeonbits.owner.Config.Key;
import org.aeonbits.owner.Config.DefaultValue;

@Sources({
    // Optional per-environment override file, e.g. -Denv=dev will look for dev.properties on classpath
    "classpath:${env}.properties",
    // Fallback to the default framework properties at classpath root
    "classpath:framework.properties"
})
public interface FrameworkConfig extends Config {
    
    // Application URLs
    @Key("baseUrl")
    @DefaultValue("https://tbcpay.ge")
    String baseUrl();
    
    @Key("apiBaseUrl")
    @DefaultValue("https://api.tbcpay.ge")
    String apiBaseUrl();

    // Browser Configuration
    @Key("browser")
    @DefaultValue("chrome")
    String browser();
    
    @Key("browserVersion")
    @DefaultValue("latest")
    String browserVersion();
    
    @Key("headless")
    @DefaultValue("false")
    boolean headless();
    
    @Key("windowSize")
    @DefaultValue("1920x1080")
    String windowSize();

    // Grid Configuration
    @Key("gridUrl")
    @DefaultValue("")
    String gridUrl();
    
    @Key("gridEnabled")
    @DefaultValue("false")
    boolean gridEnabled();
    
    @Key("gridBrowserVersion")
    @DefaultValue("")
    String gridBrowserVersion();
    
    @Key("gridPlatform")
    @DefaultValue("")
    String gridPlatform();

    // Timeouts
    @Key("explicitWaitSec")
    @DefaultValue("15")
    int explicitWaitSec();
    
    @Key("implicitWait")
    @DefaultValue("0")
    int implicitWait();
    
    @Key("pageLoadTimeout")
    @DefaultValue("60")
    int pageLoadTimeout();
    
    @Key("scriptTimeout")
    @DefaultValue("30")
    int scriptTimeout();

    // Test Configuration
    @Key("retryCount")
    @DefaultValue("2")
    int retryCount();
    
    @Key("parallelExecution")
    @DefaultValue("true")
    boolean parallelExecution();
    
    @Key("maxThreads")
    @DefaultValue("4")
    int maxThreads();
    
    @Key("testTimeout")
    @DefaultValue("300")
    int testTimeout();

    // Reporting
    @Key("allureResultsDir")
    @DefaultValue("target/allure-results")
    String allureResultsDir();
    
    @Key("screenshotOnFailure")
    @DefaultValue("true")
    boolean screenshotOnFailure();
    
    @Key("videoRecording")
    @DefaultValue("false")
    boolean videoRecording();

    // Logging
    @Key("logLevel")
    @DefaultValue("INFO")
    String logLevel();
    
    @Key("logToFile")
    @DefaultValue("true")
    boolean logToFile();
    
    @Key("logFile")
    @DefaultValue("target/test-execution.log")
    String logFile();

    // Data Management
    @Key("testDataPath")
    @DefaultValue("src/test/resources/testdata")
    String testDataPath();
    
    @Key("environment")
    @DefaultValue("qa")
    String environment();
    
    @Key("dataProviderThreadCount")
    @DefaultValue("3")
    int dataProviderThreadCount();

    // Performance
    @Key("performanceMonitoring")
    @DefaultValue("false")
    boolean performanceMonitoring();
    
    @Key("performanceThreshold")
    @DefaultValue("5000")
    int performanceThreshold();

    // Security
    @Key("encryptPasswords")
    @DefaultValue("false")
    boolean encryptPasswords();
    
    @Key("keyStorePath")
    @DefaultValue("")
    String keyStorePath();

    // Docker
    @Key("dockerEnabled")
    @DefaultValue("false")
    boolean dockerEnabled();
    
    @Key("dockerImage")
    @DefaultValue("selenium/standalone-chrome")
    String dockerImage();
    
    @Key("dockerPort")
    @DefaultValue("4444")
    int dockerPort();
}
