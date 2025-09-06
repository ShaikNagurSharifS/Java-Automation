// exceptions/core/WaitConditionException.java
package exceptions.core;

import java.time.Duration;
import java.util.function.Supplier;

public class WaitConditionException extends TimeoutException {
    private static final long serialVersionUID = 3L;
    private final String conditionDescription;
    private final Supplier<Boolean> condition;

    public WaitConditionException(String message, Duration timeoutDuration, Duration elapsedTime,
            String conditionDescription, Supplier<Boolean> condition) {
        super(message, timeoutDuration, elapsedTime, "WAIT_CONDITION");
        this.conditionDescription = conditionDescription;
        this.condition = condition;
    }

    public WaitConditionException(String message, Duration timeoutDuration, Duration elapsedTime,
            String conditionDescription, Supplier<Boolean> condition, Throwable cause) {
        super(message, timeoutDuration, elapsedTime, "WAIT_CONDITION", cause);
        this.conditionDescription = conditionDescription;
        this.condition = condition;
    }

    public String getConditionDescription() {
        return conditionDescription;
    }

    public Supplier<Boolean> getCondition() {
        return condition;
    }

    public boolean evaluateCondition() {
        if (condition == null) {
            return false;
        }
        Boolean result = condition.get();
        return result != null && result;
    }
}