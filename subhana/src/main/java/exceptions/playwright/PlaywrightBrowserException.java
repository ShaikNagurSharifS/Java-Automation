package exceptions.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import exceptions.core.BrowserException;

public class PlaywrightBrowserException extends BrowserException {
    private static final long serialVersionUID = 14L;
    private final Browser browser;
    private final Page page;

    public PlaywrightBrowserException(
            String message, String browserName, String browserVersion, Browser browser, Page page) {
        super(message, browserName, browserVersion);
        this.browser = browser;
        this.page = page;
    }

    public PlaywrightBrowserException(
            String message,
            String browserName,
            String browserVersion,
            Browser browser,
            Page page,
            Throwable cause) {
        super(message, browserName, browserVersion, cause);
        this.browser = browser;
        this.page = page;
    }

    public Browser getBrowser() {
        return browser;
    }

    public Page getPage() {
        return page;
    }
}
