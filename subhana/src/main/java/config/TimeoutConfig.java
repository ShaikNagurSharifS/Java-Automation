package config;

import java.time.Duration;

public class TimeoutConfig {
    // Global timeout settings
    public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);
    public static final Duration SHORT_TIMEOUT = Duration.ofSeconds(10);
    public static final Duration LONG_TIMEOUT = Duration.ofSeconds(60);
    public static final Duration POLLING_INTERVAL = Duration.ofMillis(500);

    // Element-specific timeouts
    public static final Duration ELEMENT_VISIBLE_TIMEOUT = Duration.ofSeconds(15);
    public static final Duration ELEMENT_CLICKABLE_TIMEOUT = Duration.ofSeconds(15);
    public static final Duration ELEMENT_PRESENCE_TIMEOUT = Duration.ofSeconds(10);

    // Page-specific timeouts
    public static final Duration PAGE_LOAD_TIMEOUT = Duration.ofSeconds(60);
    public static final Duration SCRIPT_TIMEOUT = Duration.ofSeconds(30);
    public static final Duration IMPLICIT_WAIT_TIMEOUT = Duration.ofSeconds(10);

    // Network timeouts
    public static final Duration NETWORK_IDLE_TIMEOUT = Duration.ofSeconds(15);
    public static final Duration API_RESPONSE_TIMEOUT = Duration.ofSeconds(45);

    // Retry timeouts
    public static final Duration RETRY_BACKOFF_BASE = Duration.ofSeconds(2);
    public static final int MAX_RETRY_ATTEMPTS = 3;

    public static Duration getTimeoutForOperation(String operationType) {
        return switch (operationType.toLowerCase()) {
            case "element_visible", "element_clickable" -> ELEMENT_VISIBLE_TIMEOUT;
            case "page_load" -> PAGE_LOAD_TIMEOUT;
            case "script" -> SCRIPT_TIMEOUT;
            case "network" -> NETWORK_IDLE_TIMEOUT;
            case "api" -> API_RESPONSE_TIMEOUT;
            default -> DEFAULT_TIMEOUT;
        };
    }

    private TimeoutConfig() {
        throw new UnsupportedOperationException("Utility class");
    }
}