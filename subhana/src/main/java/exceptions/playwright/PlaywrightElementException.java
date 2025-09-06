// exceptions/playwright/PlaywrightElementException.java

package exceptions.playwright;

import com.microsoft.playwright.Locator;

import exceptions.core.ElementException;

public class PlaywrightElementException extends ElementException {
    private static final long serialVersionUID = 13L;
    private final Locator playwrightLocator;

    public PlaywrightElementException(String message, String elementLocator, String pageUrl,
            Locator playwrightLocator) {
        super(message, elementLocator, pageUrl);
        this.playwrightLocator = playwrightLocator;
    }

    public PlaywrightElementException(String message, String elementLocator, String pageUrl,
            Locator playwrightLocator, Throwable cause) {
        super(message, elementLocator, pageUrl, cause);
        this.playwrightLocator = playwrightLocator;
    }

    public Locator getPlaywrightLocator() {
        return playwrightLocator;
    }
}