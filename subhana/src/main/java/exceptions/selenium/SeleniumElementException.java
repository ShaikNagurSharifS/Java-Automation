/*\n * Copyright 2025. All rights reserved.\n */
package exceptions.selenium;

import exceptions.core.ElementException;
import org.openqa.selenium.WebElement;

public class SeleniumElementException extends ElementException {
private final WebElement webElement;

public SeleniumElementException(
	String message, String elementLocator, String pageUrl, WebElement webElement) {
	super(message, elementLocator, pageUrl);
	this.webElement = webElement;
}

public SeleniumElementException(
	String message,
	String elementLocator,
	String pageUrl,
	WebElement webElement,
	Throwable cause) {
	super(message, elementLocator, pageUrl, cause);
	this.webElement = webElement;
}

public WebElement getWebElement() {
	return webElement;
}
}
