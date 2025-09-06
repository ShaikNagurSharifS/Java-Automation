package exceptions.playwright;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import exceptions.core.TimeoutException;
import java.time.Duration;

public class PlaywrightTimeoutException extends TimeoutException {
    private static final long serialVersionUID = 11L;
    private final Page page;
    private final TimeoutError nativeError;

    public PlaywrightTimeoutException(
            String message,
            Duration timeoutDuration,
            Duration elapsedTime,
            Page page,
            TimeoutError nativeError) {
        super(message, timeoutDuration, elapsedTime, "PLAYWRIGHT_OPERATION");
        this.page = page;
        this.nativeError = nativeError;
    }

    public Page getPage() {
        return page;
    }

    public TimeoutError getNativeError() {
        return nativeError;
    }
}
