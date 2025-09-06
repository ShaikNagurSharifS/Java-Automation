package exceptions.core;

public class NetworkException extends AutomationException {
    private static final long serialVersionUID = 6L;
    private final String url;
    private final int statusCode;

    public NetworkException(String message, String url, int statusCode) {
        super(message, "NETWORK_001", "Network request failed");
        this.url = url;
        this.statusCode = statusCode;
    }

    public NetworkException(String message, String url, int statusCode, Throwable cause) {
        super(message, cause, "NETWORK_002", "Network request failed");
        this.url = url;
        this.statusCode = statusCode;
    }

    public String getUrl() {
        return url;
    }

    public int getStatusCode() {
        return statusCode;
    }
}