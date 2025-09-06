
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import config.BrowserFactory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import config.PlaywrightBrowserFactory;
import exceptions.utils.TestNGRetryAnalyzer;

public class BaseTest {
    @Test(retryAnalyzer = TestNGRetryAnalyzer.class)
    public void playwrightMobileTest() {
        System.out.println("Running Playwright mobile emulation test");
        try (Playwright playwright = Playwright.create()) {
            // iPhone 12 emulation
            Browser iphoneBrowser = playwright.webkit().launch();
            Browser.NewContextOptions iphoneOptions = new Browser.NewContextOptions()
                    .setViewportSize(390, 844)
                    .setDeviceScaleFactor(3)
                    .setIsMobile(true)
                    .setUserAgent(
                            "Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/14.0 Mobile/15E148 Safari/604.1");
            try (com.microsoft.playwright.BrowserContext iphoneContext = iphoneBrowser.newContext(iphoneOptions)) {
                try (Page iphonePage = iphoneContext.newPage()) {
                    iphonePage.navigate("https://www.google.com");
                    System.out.println("iPhone 12 emulation title: " + iphonePage.title());
                }
            }
            // Android Pixel 5 emulation
            Browser androidBrowser = playwright.chromium().launch();
            Browser.NewContextOptions androidOptions = new Browser.NewContextOptions()
                    .setViewportSize(393, 851)
                    .setDeviceScaleFactor(2.75)
                    .setIsMobile(true)
                    .setUserAgent(
                            "Mozilla/5.0 (Linux; Android 11; Pixel 5) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/86.0.4240.198 Mobile Safari/537.36");
            try (com.microsoft.playwright.BrowserContext androidContext = androidBrowser.newContext(androidOptions)) {
                try (Page androidPage = androidContext.newPage()) {
                    androidPage.navigate("https://www.google.com");
                    System.out.println("Pixel 5 emulation title: " + androidPage.title());
                }
            }
        }
    }

    public static WebDriver driver;

    @Test(retryAnalyzer = TestNGRetryAnalyzer.class)
    public void openUrl() throws InterruptedException {
        String browser = System.getenv("BROWSER");
        if (browser == null || browser.isBlank()) {
            browser = "chrome"; // default
        }
        System.out.println("Running Selenium test on browser: " + browser);
        driver = BrowserFactory.createDriver(browser);
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.quit();
    }

    @Test(retryAnalyzer = TestNGRetryAnalyzer.class)
    public void playwrightWebTest() {
        String browser = System.getenv("BROWSER");
        if (browser == null || browser.isBlank()) {
            browser = "chromium"; // default
        }
        System.out.println("Running Playwright test on browser: " + browser);
        try (Playwright playwright = Playwright.create()) {
            Browser pwBrowser = PlaywrightBrowserFactory.createBrowser(playwright, browser);
            Page page = pwBrowser.newPage();
            page.navigate("https://www.google.com");
            System.out.println("Page title: " + page.title());
        }
    }
}
