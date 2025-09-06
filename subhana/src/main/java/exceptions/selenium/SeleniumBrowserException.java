/*\n * Copyright 2025. All rights reserved.\n */
package exceptions.selenium;

import exceptions.core.BrowserException;
import org.openqa.selenium.WebDriver;

public class SeleniumBrowserException extends BrowserException {
private final WebDriver webDriver;

public SeleniumBrowserException(
	String message, String browserName, String browserVersion, WebDriver webDriver) {
	super(message, browserName, browserVersion);
	this.webDriver = webDriver;
}

public SeleniumBrowserException(
	String message,
	String browserName,
	String browserVersion,
	WebDriver webDriver,
	Throwable cause) {
	super(message, browserName, browserVersion, cause);
	this.webDriver = webDriver;
}

public WebDriver getWebDriver() {
	return webDriver;
}
}
