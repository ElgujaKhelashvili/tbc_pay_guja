package ge.tbcpay.listeners;

import io.qameta.allure.Attachment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestListener {
    private static final Logger log = LoggerFactory.getLogger(TestListener.class);

    
    public void logTestStart(String testName, String className) {
        log.info("Starting test: {} in class: {}", testName, className);
    }
    
    public void logTestSuccess(String testName, String className, long duration) {
        log.info("Test PASSED: {} in class: {} (duration: {}ms)", testName, className, duration);
    }
    
    public void logTestFailure(String testName, String className, long duration, String errorMessage) {
        log.error("Test FAILED: {} in class: {} (duration: {}ms)", testName, className, duration);
        if (errorMessage != null) {
            log.error("Failure reason: {}", errorMessage);
        }
    }
    
    public void logTestSkip(String testName, String className, String skipReason) {
        log.warn("Test SKIPPED: {} in class: {}", testName, className);
        if (skipReason != null) {
            log.warn("Skip reason: {}", skipReason);
        }
    }
}
