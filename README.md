# Java-Automation

Enterprise-grade Java automation framework supporting Selenium, Playwright, TestNG, and JUnit.

## Features

- **Multi-Engine Support:** Easily switch between TestNG and JUnit via Maven profiles.
- **Browser Automation:** Selenium and Playwright integration for web UI testing.
- **Multiple Browser Support:** Run tests on Chrome, Firefox, Edge, Chromium, and more (Selenium/Playwright).
- **Robust Exception Handling:** Custom exception hierarchy for core, Selenium, and Playwright errors.
- **Retry Logic:** Centralized `RetryManager` and TestNG `RetryAnalyzer` for resilient test execution.
- **Timeout Management:** Configurable timeouts for elements, pages, scripts, and network.
- **Screenshot Capture:** Automatic screenshots on failure (Selenium/Playwright).
- **Logging:** Centralized logging with SLF4J and Java logging.
- **Reporting:** Ready for integration with reporting tools (e.g., Allure).
- **Code Quality:** Enforced by Checkstyle, PMD, SpotBugs, and JaCoCo coverage.

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- Chrome, Firefox, Edge, or Chromium browser for Selenium/Playwright

### Build & Test

```sh
# Compile
mvn -f subhana/pom.xml compile

# Run TestNG tests (default browser: Chrome)
mvn -f subhana/pom.xml -Ptestng test

# Run TestNG tests with browser selection
set BROWSER=firefox
mvn -f subhana/pom.xml -Ptestng test

# Run JUnit tests
mvn -f subhana/pom.xml -Pjunit test
```

### Browser Selection Example

- To run tests on a specific browser, set the `BROWSER` environment variable before running tests:
  - For Selenium: Chrome, Firefox, Edge
  - For Playwright: Chromium, Firefox, WebKit

```sh
set BROWSER=firefox
mvn -f subhana/pom.xml -Ptestng test
```

### Project Structure

- `src/main/java/config/` — Timeout and exception configuration
- `src/main/java/exceptions/` — Exception hierarchy for core, Selenium, Playwright
- `src/main/java/exceptions/utils/` — Utilities: ExceptionHandler, Logger, RetryManager, ScreenshotUtils, TimeoutUtils
- `src/test/java/` — Example tests for Selenium, Playwright, and base test harness
- `src/test/resources/testng.xml` — TestNG suite configuration

### Key Classes

- `ExceptionHandler` — Centralized exception handling, retry, and screenshot logic
- `RetryManager` — Configurable retry logic for tests and operations
- `ScreenshotUtils` — Utility for saving screenshots (Selenium/Playwright)
- `TestNGRetryAnalyzer` — TestNG retry integration using `RetryManager`
- `TimeoutConfig` — Centralized timeout settings

### Exception Hierarchy

- `AutomationException` — Base exception for all automation errors
- `TimeoutException`, `WaitConditionException`, `BrowserException`, `ElementException`, `NetworkException`
- Selenium/Playwright-specific: `SeleniumTimeoutException`, `PlaywrightTimeoutException`, etc.

### Customization

-

### Multiple Browser Support

**Selenium:**

- Supported browsers: Chrome, Firefox, Edge, Chromium (via WebDriverManager).
- Example:

````java
WebDriver driver = BrowserFactory.createDriver(System.getenv("BROWSER"));
    ```java
  WebDriver driver = new ChromeDriver(); // or new FirefoxDriver(), new EdgeDriver()
  ```
- **Playwright:**

````

**Playwright:**

- Supported browsers: Chromium, Firefox, WebKit.
- Example:
  - Supported browsers: Chromium, Firefox, WebKit.
  - Example:
    ```java
    Playwright playwright = Playwright.create();
    Browser browser = playwright.chromium().launch(); // or playwright.firefox(), playwright.webkit()
    ```

```java
Playwright playwright = Playwright.create();
Browser browser = PlaywrightBrowserFactory.createBrowser(playwright, System.getenv("BROWSER"));
```

**Playwright Mobile Emulation:**

- Emulate iPhone and Android devices using Playwright:

```java
try (Playwright playwright = Playwright.create()) {
  // iPhone 12 emulation
  Browser iphoneBrowser = playwright.webkit().launch();
  Browser.NewContextOptions iphoneOptions = new Browser.NewContextOptions()
    .setViewportSize(390, 844)
    .setDeviceScaleFactor(3)
    .setIsMobile(true)
    .setUserAgent("Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/14.0 Mobile/15E148 Safari/604.1");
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
    .setUserAgent("Mozilla/5.0 (Linux; Android 11; Pixel 5) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/86.0.4240.198 Mobile Safari/537.36");
  try (com.microsoft.playwright.BrowserContext androidContext = androidBrowser.newContext(androidOptions)) {
    try (Page androidPage = androidContext.newPage()) {
      androidPage.navigate("https://www.google.com");
      System.out.println("Pixel 5 emulation title: " + androidPage.title());
    }
  }
}
```

- Configure browser selection via environment variables, config files, or test parameters as needed.

- Configure timeouts and retry attempts in `TimeoutConfig` and `ExceptionConfig`
- Extend exception classes for custom error handling
- Add listeners to `testng.xml` for reporting or screenshot attachments

### Code Quality

- Static analysis: Checkstyle, PMD, SpotBugs
- Test coverage: JaCoCo

### Contributing

1. Fork the repo and create your branch.
2. Add/modify tests in `src/test/java/`.
3. Run `mvn test` to validate.
4. Submit a pull request.

### License

MIT
