package Playwright.examples;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.LoadState;
import exceptions.playwright.PlaywrightTimeoutException;
import exceptions.playwright.PlaywrightWaitException;
import exceptions.utils.ExceptionHandler;
import java.time.Duration;

public class PlaywrightTimeoutExample {
    private final Page page;
    private static final int MAX_RETRIES = 3;

    public PlaywrightTimeoutExample(Page page) {
        this.page = page;
    }

    public void clickWithRetry(String selector, Duration timeout) throws PlaywrightTimeoutException {
        int attempt = 0;
        while (true) {
            long start = System.currentTimeMillis();
            try {
                page.locator(selector).click(new Locator.ClickOptions().setTimeout(timeout.toMillis()));
                return; // success
            } catch (TimeoutError e) {
                long elapsed = System.currentTimeMillis() - start;
                PlaywrightTimeoutException exception = new PlaywrightTimeoutException(
                        "Click operation timed out for: " + selector,
                        timeout,
                        Duration.ofMillis(elapsed),
                        page,
                        e);

                ExceptionHandler.handleException(exception, "clickWithRetry", attempt);
                attempt++;
                if (attempt >= MAX_RETRIES) {
                    throw exception;
                }
                timeout = ExceptionHandler.getRecommendedTimeout(exception);
            }
        }
    }

    public void waitForNetworkIdle(Duration timeout) {
        int attempt = 0;
        while (true) {
            long start = System.currentTimeMillis();
            try {
                page.waitForLoadState(
                        LoadState.NETWORKIDLE,
                        new Page.WaitForLoadStateOptions().setTimeout(timeout.toMillis()));
                return; // success
            } catch (TimeoutError e) {
                long elapsed = System.currentTimeMillis() - start;
                PlaywrightWaitException exception = new PlaywrightWaitException(
                        "Network idle state not reached within timeout",
                        timeout,
                        Duration.ofMillis(elapsed),
                        "Network idle state",
                        () -> page.evaluate("document.readyState").equals("complete"),
                        page,
                        null,
                        "waitForLoadState");

                ExceptionHandler.handleException(exception, "waitForNetworkIdle", attempt);
                attempt++;
                if (attempt >= MAX_RETRIES) {
                    throw exception;
                }
                timeout = ExceptionHandler.getRecommendedTimeout(exception);
            }
        }
    }
}
