// exceptions/selenium/SeleniumTimeoutException.java
package exceptions.selenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import exceptions.core.TimeoutException;

public class SeleniumTimeoutException extends TimeoutException {
    private final WebDriver webDriver;
    private final org.openqa.selenium.TimeoutException nativeException;

    public SeleniumTimeoutException(String message, Duration timeoutDuration, Duration elapsedTime,
            WebDriver webDriver, org.openqa.selenium.TimeoutException nativeException) {
        super(message, timeoutDuration, elapsedTime, "SELENIUM_OPERATION");
        this.webDriver = webDriver;
        this.nativeException = nativeException;
    }

    public WebDriver getWebDriver() {
        return webDriver;
    }

    public org.openqa.selenium.TimeoutException getNativeException() {
        return nativeException;
    }
}
