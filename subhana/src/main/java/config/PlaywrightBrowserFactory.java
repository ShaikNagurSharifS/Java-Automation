package config;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;

public class PlaywrightBrowserFactory {
    public static Browser createBrowser(Playwright playwright, String browser) {
        switch (browser.toLowerCase()) {
            case "chromium" -> {
                return playwright.chromium().launch();
            }
            case "firefox" -> {
                return playwright.firefox().launch();
            }
            case "webkit" -> {
                return playwright.webkit().launch();
            }
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }
}
