package exceptions.utils;

import java.time.Duration;
import java.util.logging.Logger;

import config.TimeoutConfig;
import exceptions.core.TimeoutException;

public class RetryManager {
    private static final Logger logger = Logger.getLogger(RetryManager.class.getName());

    private int maxRetries = TimeoutConfig.MAX_RETRY_ATTEMPTS;
    private Duration baseRetryDelay = TimeoutConfig.RETRY_BACKOFF_BASE;

    public boolean shouldRetry(int attemptCount) {
        boolean result = attemptCount < maxRetries;
        logger.fine(() -> "shouldRetry: attemptCount=" + attemptCount + ", maxRetries=" + maxRetries + " -> " + result);
        return result;
    }

    public Duration getRetryDelay(int attemptCount) {
        long delayMillis = (long) (baseRetryDelay.toMillis() * Math.pow(2, attemptCount));
        Duration delay = Duration.ofMillis(delayMillis);
        logger.fine(() -> "getRetryDelay: attemptCount=" + attemptCount + ", delayMillis=" + delayMillis);
        return delay;
    }

    public int getMaxRetries() {
        logger.fine(() -> "getMaxRetries -> " + maxRetries);
        return maxRetries;
    }

    public void setMaxRetries(int maxRetries) {
        logger.fine(() -> "setMaxRetries: from " + this.maxRetries + " to " + maxRetries);
        this.maxRetries = maxRetries;
    }

    public void setBaseRetryDelay(Duration baseRetryDelay) {
        logger.fine(() -> "setBaseRetryDelay: from " + this.baseRetryDelay + " to " + baseRetryDelay);
        this.baseRetryDelay = baseRetryDelay;
    }

    public Duration calculateDynamicTimeout(TimeoutException exception, int attemptCount) {
        Duration originalTimeout = exception.getTimeoutDuration();
        double multiplier = 1.0 + (0.2 * (attemptCount + 1));
        Duration calculated = Duration.ofMillis((long) (originalTimeout.toMillis() * multiplier));
        logger.fine(() -> "calculateDynamicTimeout: original=" + originalTimeout.toMillis() + "ms, attemptCount="
                + attemptCount + ", multiplier=" + multiplier + " -> " + calculated.toMillis() + "ms");
        return calculated;
    }
}