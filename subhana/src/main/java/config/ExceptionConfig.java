package config;

public class ExceptionConfig {

    public static final boolean ENABLE_SCREENSHOTS = true;
    public static final String SCREENSHOT_DIRECTORY = "./screenshots/";
    public static final boolean LOG_TO_FILE = true;
    public static final String LOG_FILE_PATH = "./logs/automation.log";
    public static final int MAX_RETRY_ATTEMPTS = 3;

    // Error code mappings
    public static final String ELEMENT_NOT_FOUND = "ELEMENT_404";
    public static final String TIMEOUT_EXCEEDED = "TIMEOUT_408";
    public static final String NETWORK_ERROR = "NETWORK_500";

    // prevent instantiation
    private ExceptionConfig() {
        throw new UnsupportedOperationException("Utility class");
    }
}
