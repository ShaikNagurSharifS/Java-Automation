package exceptions.core;

public class ElementException extends AutomationException {
    private static final long serialVersionUID = 5L;
    private final String elementLocator;
    private final String pageUrl;

    public ElementException(String message, String elementLocator, String pageUrl) {
        super(message, "ELEMENT_001", "Element interaction failed");
        this.elementLocator = elementLocator;
        this.pageUrl = pageUrl;
    }

    public ElementException(String message, String elementLocator, String pageUrl, Throwable cause) {
        super(message, cause, "ELEMENT_002", "Element interaction failed");
        this.elementLocator = elementLocator;
        this.pageUrl = pageUrl;
    }

    public String getElementLocator() {
        return elementLocator;
    }

    public String getPageUrl() {
        return pageUrl;
    }
}