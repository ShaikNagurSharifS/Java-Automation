/*\n * Copyright 2025. All rights reserved.\n */
package exceptions.selenium;

import exceptions.core.WaitConditionException;
import java.time.Duration;
import java.util.function.Supplier;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class SeleniumWaitException extends WaitConditionException {
private final WebDriver webDriver;
private final ExpectedCondition<?> expectedCondition;
private final WebElement targetElement;

public SeleniumWaitException(
	String message,
	Duration timeoutDuration,
	Duration elapsedTime,
	String conditionDescription,
	Supplier<Boolean> condition,
	WebDriver webDriver,
	ExpectedCondition<?> expectedCondition,
	WebElement targetElement) {
	super(message, timeoutDuration, elapsedTime, conditionDescription, condition);
	this.webDriver = webDriver;
	this.expectedCondition = expectedCondition;
	this.targetElement = targetElement;
}

public WebDriver getWebDriver() {
	return webDriver;
}

public ExpectedCondition<?> getExpectedCondition() {
	return expectedCondition;
}

public WebElement getTargetElement() {
	return targetElement;
}
}
