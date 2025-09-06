package exceptions.utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class TestNGRetryAnalyzer implements IRetryAnalyzer {
    private int attempt = 0;
    private final RetryManager retryManager = new RetryManager();

    @Override
    public boolean retry(ITestResult result) {
        boolean shouldRetry = retryManager.shouldRetry(attempt);
        if (shouldRetry) {
            attempt++;
            ExceptionLogger.logException(
                    new exceptions.core.AutomationException(
                            "Retrying test: " + result.getName(),
                            "RETRY_TEST", result.getTestContext().getName(), null),
                    result.getName());
        }
        return shouldRetry;
    }
}
