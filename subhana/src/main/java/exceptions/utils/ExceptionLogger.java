/*\n * Copyright 2025. All rights reserved.\n */
package exceptions.utils;

import exceptions.core.AutomationException;
import java.time.LocalDateTime;
import java.util.logging.Logger;

public class ExceptionLogger {
private static final Logger logger = Logger.getLogger(ExceptionLogger.class.getName());

@SuppressWarnings("LoggerStringConcat")
public static void logException(AutomationException exception, String operationName) {
	String logMessage =
		String.format(
			"[%s] Operation: %s | Error: %s | Code: %s | Context: %s",
			LocalDateTime.now(),
			operationName,
			exception.getMessage(),
			exception.getErrorCode(),
			exception.getContext());

	logger.severe(logMessage);

	if (exception.getCause() != null) {
	logger.severe("Root Cause: " + exception.getCause().getMessage());
	}
}

@SuppressWarnings("LoggerStringConcat")
public static void logScreenshot(String screenshotPath) {
	logger.info("Screenshot saved at: " + screenshotPath);
}
}
