package Selenium.handlingExamples;

import exceptions.selenium.SeleniumTimeoutException;
import exceptions.utils.ExceptionHandler;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumTimeoutExample {
    private WebDriver driver;
    private static final int MAX_RETRIES = 3;

    public WebElement waitForElementVisible(String locator, Duration timeout) {
        int attempt = 0;
        while (true) {
            long start = System.currentTimeMillis();
            try {
                WebDriverWait wait = new WebDriverWait(driver, timeout);
                return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.cssSelector(locator)));
            } catch (org.openqa.selenium.TimeoutException e) {
                long elapsed = System.currentTimeMillis() - start;
                SeleniumTimeoutException exception = new SeleniumTimeoutException(
                        "Element not visible within timeout: " + locator,
                        timeout,
                        Duration.ofMillis(elapsed),
                        driver,
                        e);

                ExceptionHandler.handleException(exception, "waitForElementVisible", attempt);
                attempt++;
                if (attempt >= MAX_RETRIES) {
                    throw exception;
                }
                timeout = ExceptionHandler.getRecommendedTimeout(exception);
            }
        }
    }
}
