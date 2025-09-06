package exceptions.core;

public class AutomationException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final String errorCode;
    private final String context;
    private final String screenshotPath;

    public AutomationException(String message) {
        this(message, "AUTOMATION_001", null, null);
    }

    public AutomationException(String message, String errorCode) {
        this(message, errorCode, null, null);
    }

    public AutomationException(String message, String errorCode, String context) {
        this(message, errorCode, context, null);
    }

    public AutomationException(String message, String errorCode, String context, String screenshotPath) {
        super(message);
        this.errorCode = errorCode;
        this.context = context;
        this.screenshotPath = screenshotPath;
    }

    public AutomationException(String message, Throwable cause, String errorCode, String context) {
        super(message, cause);
        this.errorCode = errorCode;
        this.context = context;
        this.screenshotPath = null;
    }

    // Getters
    public String getErrorCode() {
        return errorCode;
    }

    public String getContext() {
        return context;
    }

    public String getScreenshotPath() {
        return screenshotPath;
    }

    @Override
    public String toString() {
        return String.format("AutomationException{errorCode='%s', context='%s', message='%s', screenshot='%s'}",
                errorCode, context, getMessage(), screenshotPath);
    }
}