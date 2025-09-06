package exceptions.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.ScreenshotType;

public final class ScreenshotUtils {
    private ScreenshotUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static Path ensureDirectory(String dir) throws IOException {
        Path d = Paths.get(dir);
        if (!Files.exists(d)) {
            Files.createDirectories(d);
        }
        return d;
    }

    public static String saveWebDriverScreenshot(WebDriver driver, String directory, String filename)
            throws IOException {
        if (driver == null)
            throw new IllegalArgumentException("driver is null");
        Path dir = ensureDirectory(directory);
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path dest = dir.resolve(filename);
        Files.copy(src.toPath(), dest);
        return dest.toString();
    }

    public static String savePlaywrightScreenshot(Page page, String directory, String filename) throws IOException {
        if (page == null)
            throw new IllegalArgumentException("page is null");
        Path dir = ensureDirectory(directory);
        Path dest = dir.resolve(filename);
        // Playwright API accepts Path for screenshot options
        page.screenshot(new Page.ScreenshotOptions().setPath(dest).setType(ScreenshotType.PNG));
        return dest.toString();
    }
}
