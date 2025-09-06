package exceptions.core;

import java.time.Duration;

public class TimeoutException extends AutomationException {
    private static final long serialVersionUID = 2L;
    private final Duration timeoutDuration;
    private final Duration elapsedTime;
    private final String operationType;

    public TimeoutException(String message, Duration timeoutDuration, Duration elapsedTime, String operationType) {
        super(message, "TIMEOUT_001", "Operation timed out");
        this.timeoutDuration = timeoutDuration;
        this.elapsedTime = elapsedTime;
        this.operationType = operationType;
    }

    public TimeoutException(String message, Duration timeoutDuration, Duration elapsedTime,
            String operationType, Throwable cause) {
        super(message, cause, "TIMEOUT_002", "Operation timed out");
        this.timeoutDuration = timeoutDuration;
        this.elapsedTime = elapsedTime;
        this.operationType = operationType;
    }

    public Duration getTimeoutDuration() {
        return timeoutDuration;
    }

    public Duration getElapsedTime() {
        return elapsedTime;
    }

    public String getOperationType() {
        return operationType;
    }

    @Override
    public String toString() {
        return String.format("TimeoutException{operation='%s', timeout=%s, elapsed=%s, message='%s'}",
                operationType, timeoutDuration, elapsedTime, getMessage());
    }
}