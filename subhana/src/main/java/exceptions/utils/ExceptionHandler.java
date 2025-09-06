// exceptions/utils/ExceptionHandler.java
package exceptions.utils;

import java.time.Duration;
import java.util.logging.Logger;
import java.io.IOException;

import exceptions.core.AutomationException;
import exceptions.core.BrowserException;
import exceptions.core.NetworkException;
import exceptions.core.TimeoutException;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;

public class ExceptionHandler {

    private static final Logger logger = Logger.getLogger(ExceptionHandler.class.getName());
    // use static ExceptionLogger methods
    private static final RetryManager retryManager = new RetryManager();

    public static void handleException(AutomationException exception, String operationName) {
        handleException(exception, operationName, 0);
    }

    public static void handleException(AutomationException exception, String operationName, int attemptCount) {
        ExceptionLogger.logException(exception, operationName);

        if (shouldRetry(exception, attemptCount)) {
            Duration retryDelay = retryManager.getRetryDelay(attemptCount);
            logger.info(String.format("Retrying operation '%s' in %s ms (attempt %d/%d)",
                    operationName, retryDelay.toMillis(), attemptCount + 1, retryManager.getMaxRetries()));

            try {
                Thread.sleep(retryDelay.toMillis());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } else if (isCritical(exception)) {
            takeScreenshot(exception);
            throw exception;
        }
    }

    public static boolean shouldRetry(AutomationException exception, int attemptCount) {
        if (attemptCount >= retryManager.getMaxRetries()) {
            return false;
        }

        return exception instanceof TimeoutException ||
                exception instanceof NetworkException ||
                (exception != null && exception.getErrorCode() != null && exception.getErrorCode().startsWith("RETRY"));
    }

    public static boolean isCritical(AutomationException exception) {
        if (exception == null) {
            return false;
        }

        if (exception instanceof BrowserException) {
            return true;
        }

        String code = exception.getErrorCode();
        String message = exception.getMessage();

        boolean codeCritical = "CRITICAL".equals(code) || (code != null && code.startsWith("CRITICAL"));
        boolean messageCritical = message != null && (message.contains("fatal") || message.contains("critical"));

        return codeCritical || messageCritical;
    }

    private static void takeScreenshot(AutomationException exception) {
        // Screenshot implementation — try Selenium then Playwright
        if (!config.ExceptionConfig.ENABLE_SCREENSHOTS)
            return;

        String baseName = exception.getErrorCode() != null ? exception.getErrorCode() : "unknown";
        String fileName = String.format("screenshot_%s_%d.png", baseName, System.currentTimeMillis());

        try {
            // Try Selenium WebDriver if available on exception
            Method m = exception.getClass().getMethod("getWebDriver");
            Object wd = m.invoke(exception);
            if (wd instanceof org.openqa.selenium.WebDriver driver) {
                String saved = ScreenshotUtils.saveWebDriverScreenshot(driver,
                        config.ExceptionConfig.SCREENSHOT_DIRECTORY, fileName);
                ExceptionLogger.logScreenshot(saved);
                return;
            }
        } catch (NoSuchMethodException ignored) {
            // no webdriver on exception
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | SecurityException
                | IOException ex) {
            ExceptionLogger.logException(new exceptions.core.AutomationException(
                    "Failed to capture webdriver screenshot", ex, "SCREENSHOT_FAIL", null), "takeScreenshot");
        }

        try {
            // Try Playwright Page
            Method m2 = exception.getClass().getMethod("getPage");
            Object page = m2.invoke(exception);
            if (page instanceof com.microsoft.playwright.Page p) {
                String saved = ScreenshotUtils.savePlaywrightScreenshot(p,
                        config.ExceptionConfig.SCREENSHOT_DIRECTORY, fileName);
                ExceptionLogger.logScreenshot(saved);
                return;
            }
        } catch (NoSuchMethodException ignored) {
            // no page on exception
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | SecurityException
                | java.io.IOException ex) {
            ExceptionLogger.logException(new exceptions.core.AutomationException(
                    "Failed to capture playwright screenshot", ex, "SCREENSHOT_FAIL", null), "takeScreenshot");
        }

        // Fallback: just log the filename (no actual screenshot captured)
        ExceptionLogger.logScreenshot(config.ExceptionConfig.SCREENSHOT_DIRECTORY + fileName);
    }

    public static Duration getRecommendedTimeout(TimeoutException timeoutException) {
        if (timeoutException == null) {
            // fallback when no timeout information is available
            return Duration.ofSeconds(0);
        }

        Duration originalTimeout = timeoutException.getTimeoutDuration();
        if (originalTimeout == null) {
            // fallback when the timeout duration is not provided
            return Duration.ofSeconds(0);
        }

        long extraSeconds = originalTimeout.getSeconds() / 2;
        return originalTimeout.plusSeconds(extraSeconds);
    }

    private ExceptionHandler() {
        throw new UnsupportedOperationException("Utility class");
    }
}