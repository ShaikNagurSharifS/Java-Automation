package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Simple RetryAnalyzer with configurable max retries via system property 'retry.max' (default 2).
 */
public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempt = 0;
    private final int maxRetry;

    public RetryAnalyzer() {
        String v = System.getProperty("retry.max");
        int m = 2;
        try {
            if (v != null) m = Integer.parseInt(v);
        } catch (NumberFormatException ignored) {}
        this.maxRetry = m;
    }

    @Override
    public boolean retry(ITestResult result) {
        if (attempt < maxRetry) {
            attempt++;
            try {
                // small backoff
                Thread.sleep(200L * attempt);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            return true;
        }
        return false;
    }
}
