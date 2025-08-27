package ge.tbcpay.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    private static final Logger log = LoggerFactory.getLogger(BasePage.class);
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement el = waitForVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected WebElement waitForVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected List<WebElement> waitForVisible(List<WebElement> elements) {
        return wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    protected void click(WebElement element) {
        log.info("Clicking on element: {}", element.toString());
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void type(WebElement element, String text) {
        WebElement el= waitForClickable(element);
        el.clear();
        log.info("Typing: {} into element: {}", text, element.toString());
        el.click();
        el.sendKeys(text);
        log.info("Typing finished");
    }

    protected int getElementInnerNumber(WebElement element) {
        waitForVisible(element);
        return Integer.parseInt(element.getText());
    }

    protected String getAttributeValue(WebElement element, String attribute) {
        try {
            WebElement el = waitForVisible(element);
            log.info("Getting attribute {} from element: {}", attribute, element.toString());
            return el.getAttribute(attribute);
        } catch (Exception e) {
            log.warn("Failed to get attribute {} from element: {}", attribute, element, e);
            return null;
        }
    }

    protected void clickItem(List<WebElement> items, String text) {
        waitForVisible(items).stream()
                .filter(e -> e.getText().contains(text))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Item not found: " + text))
                .click();
    }

    protected boolean isPercentageCorrect(double baseAmount, double percentage, double expectedAmount) {
        double calculated = (baseAmount * percentage) / 100.0;
        double tolerance = 0.01;
        log.info("Expected amount: {}, calculated amount: {}, tolerance: {}", expectedAmount, calculated, tolerance);
        return Math.abs(calculated - expectedAmount) <= tolerance;
    }

    public abstract boolean isLoaded();
}
