package exceptions.playwright;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import exceptions.core.WaitConditionException;
import java.time.Duration;
import java.util.function.Supplier;

public class PlaywrightWaitException extends WaitConditionException {
    private static final long serialVersionUID = 12L;
    private final Page page;
    private final Locator targetLocator;
    private final String waitForMethod;

    public PlaywrightWaitException(
            String message,
            Duration timeoutDuration,
            Duration elapsedTime,
            String conditionDescription,
            Supplier<Boolean> condition,
            Page page,
            Locator targetLocator,
            String waitForMethod) {
        super(message, timeoutDuration, elapsedTime, conditionDescription, condition);
        this.page = page;
        this.targetLocator = targetLocator;
        this.waitForMethod = waitForMethod;
    }

    public Page getPage() {
        return page;
    }

    public Locator getTargetLocator() {
        return targetLocator;
    }

    public String getWaitForMethod() {
        return waitForMethod;
    }
}
