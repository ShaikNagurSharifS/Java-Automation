import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import exceptions.utils.TestNGRetryAnalyzer;

public class BaseTest {
    public static WebDriver driver;

    @Test(retryAnalyzer = TestNGRetryAnalyzer.class)
    public void openUrl() throws InterruptedException {
        // Example: fail once to trigger retry
        if (Math.random() < 0.5) {
            throw new RuntimeException("Simulated failure for retry");
        }
        System.out.println("This is Selenium test method.");
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        Thread.sleep(5000); // Pause for 5 seconds to see the browser
        driver.quit();
    }

    @Test
    public void playwrightWebTest() {
        System.out.println("This is playwright test method.");
        // Playwright test logic would go here
        // Uncomment and initialize Playwright properly to use Page
        Playwright playwright = Playwright.create();
        try (Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false))) {
            Page page = browser.newPage();
            page.navigate("https://www.google.com");
        }
        System.out.println("Playwright Page object is not initialized. This is a placeholder test.");
    }

    @Test
    public void mobileTest() {
        try (Playwright playwright = Playwright.create()) {
            BrowserType chromium = playwright.chromium();
            Browser browser = chromium.launch(new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                    .setViewportSize(375, 667) // typical iPhone 6/7/8 size
                    .setUserAgent("Mozilla/5.0 (iPhone; CPU iPhone OS 13_6 like Mac OS X)...")
                    .setDeviceScaleFactor(2)
                    .setIsMobile(true));

            // BrowserContext context = browser.newContext(playwright.devices().get("iPhone
            // 11"));

            Page page = context.newPage();
            page.navigate("https://www.google.com");
            page.waitForTimeout(5000);

            // your automation code here
            System.out.println(page.title());
        }
    }
}