package exceptions.utils;

import exceptions.core.AutomationException;
import exceptions.core.BrowserException;
import exceptions.core.NetworkException;
import exceptions.core.TimeoutException;
import config.ExceptionConfig;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ExceptionHandler {

    private static final Logger logger = Logger.getLogger(ExceptionHandler.class.getName());
    private static final RetryManager retryManager = new RetryManager();

    // Private constructor to prevent instantiation
    private ExceptionHandler() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static void handleException(AutomationException exception, String operationName) {
        handleException(exception, operationName, 0);
    }

    public static void handleException(AutomationException exception, String operationName, int attemptCount) {
        if (exception == null) {
            logger.log(Level.WARNING, "Attempted to handle null exception for operation: {0}", operationName);
            return;
        }

        ExceptionLogger.logException(exception, operationName);

        if (shouldRetry(exception, attemptCount)) {
            Duration retryDelay = retryManager.getRetryDelay(attemptCount);
            logger.info(String.format("Retrying operation '%s' in %s ms (attempt %d/%d)",
                    operationName, retryDelay.toMillis(), attemptCount + 1, retryManager.getMaxRetries()));

            try {
                Thread.sleep(retryDelay.toMillis());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.log(Level.WARNING, "Retry sleep interrupted for operation: {0}", operationName);
            }
        } else if (isCritical(exception)) {
            takeScreenshot(exception);
            throw exception;
        }
    }

    public static boolean shouldRetry(AutomationException exception, int attemptCount) {
        if (exception == null || attemptCount >= retryManager.getMaxRetries()) {
            return false;
        }

        return exception instanceof TimeoutException ||
                exception instanceof NetworkException ||
                (exception.getErrorCode() != null && exception.getErrorCode().startsWith("RETRY"));
    }

    public static boolean isCritical(AutomationException exception) {
        if (exception == null) {
            return false;
        }

        if (exception instanceof BrowserException) {
            return true;
        }

        String errorCode = exception.getErrorCode();
        String message = exception.getMessage();

        boolean isCodeCritical = errorCode != null &&
                (errorCode.equals("CRITICAL") || errorCode.startsWith("CRITICAL_"));
        boolean isMessageCritical = message != null &&
                (message.toLowerCase().contains("fatal") || message.toLowerCase().contains("critical"));

        return isCodeCritical || isMessageCritical;
    }

    private static void takeScreenshot(AutomationException exception) {
        if (!isScreenshotEnabled()) {
            return;
        }

        String screenshotPath = captureScreenshot(exception);
        if (screenshotPath != null) {
            ExceptionLogger.logScreenshot(screenshotPath);
            attachScreenshotToAllure(screenshotPath);
        }
    }

    private static boolean isScreenshotEnabled() {
        try {
            return ExceptionConfig.ENABLE_SCREENSHOTS;
        } catch (Exception e) {
            logger.log(Level.WARNING, "Failed to read screenshot configuration", e);
            return false;
        }
    }

    private static String captureScreenshot(AutomationException exception) {
        String baseName = exception.getErrorCode() != null ? exception.getErrorCode() : "unknown";
        String fileName = String.format("screenshot_%s_%d.png", baseName, System.currentTimeMillis());

        try {
            // Try Selenium first
            String seleniumPath = captureSeleniumScreenshot(exception, fileName);
            if (seleniumPath != null) {
                return seleniumPath;
            }

            // Try Playwright second
            String playwrightPath = capturePlaywrightScreenshot(exception, fileName);
            if (playwrightPath != null) {
                return playwrightPath;
            }

            // Fallback: just return the intended path
            return getScreenshotDirectory() + fileName;

        } catch (IOException e) {
            logger.log(Level.WARNING, "Failed to capture screenshot", e);
            return getScreenshotDirectory() + fileName;
        } catch (RuntimeException e) {
            logger.log(Level.WARNING, "Unexpected error while capturing screenshot", e);
            return getScreenshotDirectory() + fileName;
        }
    }

    private static String captureSeleniumScreenshot(AutomationException exception, String fileName) throws IOException {
        try {
            Method getWebDriverMethod = exception.getClass().getMethod("getWebDriver");
            Object webDriver = getWebDriverMethod.invoke(exception);

            if (webDriver instanceof org.openqa.selenium.WebDriver webDriver1) {
                return ScreenshotUtils.saveWebDriverScreenshot(webDriver1,
                        getScreenshotDirectory(),
                        fileName);
            }
        } catch (NoSuchMethodException e) {
            // Expected - exception doesn't have getWebDriver method
        } catch (IllegalAccessException | InvocationTargetException | SecurityException e) {
            logger.log(Level.WARNING, "Failed to capture Selenium screenshot", e);
        }
        return null;
    }

    private static String capturePlaywrightScreenshot(AutomationException exception, String fileName)
            throws IOException {
        try {
            Method getPageMethod = exception.getClass().getMethod("getPage");
            Object page = getPageMethod.invoke(exception);

            if (page instanceof com.microsoft.playwright.Page page1) {
                return ScreenshotUtils.savePlaywrightScreenshot(page1,
                        getScreenshotDirectory(),
                        fileName);
            }
        } catch (NoSuchMethodException e) {
            // Expected - exception doesn't have getPage method
        } catch (IllegalAccessException | InvocationTargetException e) {
            logger.log(Level.WARNING, "Failed to capture Playwright screenshot", e);
        } catch (SecurityException e) {
            logger.log(Level.WARNING, "Security exception while capturing Playwright screenshot", e);
        }
        return null;
    }

    private static String getScreenshotDirectory() {
        try {
            return ExceptionConfig.SCREENSHOT_DIRECTORY;
        } catch (Exception e) {
            logger.log(Level.WARNING, "Failed to get screenshot directory", e);
            return "./screenshots/";
        }
    }

    private static void attachScreenshotToAllure(String screenshotPath) {
        try {
            // Use reflection to avoid hard dependency on Allure
            Class<?> allureClass = Class.forName("io.qameta.allure.Allure");
            Method addAttachmentMethod = allureClass.getMethod("addAttachment",
                    String.class, String.class, InputStream.class);

            try (InputStream is = new FileInputStream(screenshotPath)) {
                addAttachmentMethod.invoke(null, "Screenshot", "image/png", is);
            }
        } catch (ClassNotFoundException e) {
            // Allure not available - this is expected in some environments
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException | IOException
                | SecurityException e) {
            logger.log(Level.WARNING, "Failed to attach screenshot to Allure", e);
        }
    }

    public static Duration getRecommendedTimeout(TimeoutException timeoutException) {
        if (timeoutException == null) {
            return Duration.ofSeconds(30); // Default fallback
        }

        Duration originalTimeout = timeoutException.getTimeoutDuration();
        if (originalTimeout == null) {
            return Duration.ofSeconds(45); // Default for unknown timeout
        }

        // Add 50% more time for retry
        long extraSeconds = Math.max(5, originalTimeout.getSeconds() / 2);
        return originalTimeout.plusSeconds(extraSeconds);
    }
}