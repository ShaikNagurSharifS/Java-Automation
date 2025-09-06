package exceptions.utils;

import java.time.Duration;
import java.time.Instant;

public class TimeoutUtils {

    public static Duration calculateElapsedTime(Instant startTime) {
        return Duration.between(startTime, Instant.now());
    }

    public static boolean isTimeoutApproaching(Duration elapsedTime, Duration totalTimeout) {
        // Warn when 80% of timeout has passed
        return elapsedTime.toMillis() > totalTimeout.toMillis() * 0.8;
    }

    public static String formatDuration(Duration duration) {
        return String.format("%d.%03ds",
                duration.getSeconds(),
                duration.toMillis() % 1000);
    }

    public static Duration getRemainingTime(Instant startTime, Duration totalTimeout) {
        Duration elapsed = calculateElapsedTime(startTime);
        return totalTimeout.minus(elapsed);
    }

    private TimeoutUtils() {
        throw new UnsupportedOperationException("Utility class");
    }
}