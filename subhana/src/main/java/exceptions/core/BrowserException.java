package exceptions.core;

public class BrowserException extends AutomationException {
    private static final long serialVersionUID = 4L;
    private final String browserName;
    private final String browserVersion;

    public BrowserException(String message, String browserName, String browserVersion) {
        super(message, "BROWSER_001", "Browser operation failed");
        this.browserName = browserName;
        this.browserVersion = browserVersion;
    }

    public BrowserException(String message, String browserName, String browserVersion, Throwable cause) {
        super(message, cause, "BROWSER_002", "Browser operation failed");
        this.browserName = browserName;
        this.browserVersion = browserVersion;
    }

    public String getBrowserName() {
        return browserName;
    }

    public String getBrowserVersion() {
        return browserVersion;
    }
}