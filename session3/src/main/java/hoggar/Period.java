package hoggar;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * A UML data type: an immutable value with value equality. A record gives both.
 * The invariant is checked in the compact constructor: an invalid Period cannot exist.
 */
public record Period(LocalDateTime start, LocalDateTime end) {

    public Period {
        if (start == null || end == null || !end.isAfter(start)) {
            throw new IllegalArgumentException("a period must end after it starts");
        }
        if (Duration.between(start, end).toMinutes() % 60 != 0) {
            throw new IllegalArgumentException("a period lasts a whole number of hours (R-2)");
        }
    }

    public int hours() {
        return (int) Duration.between(start, end).toHours();
    }

    /** Touching periods (10:00-12:00 and 12:00-14:00) do not overlap. */
    public boolean overlaps(Period other) {
        return start.isBefore(other.end) && other.start.isBefore(end);
    }

    public boolean contains(LocalDateTime moment) {
        return !moment.isBefore(start) && moment.isBefore(end);
    }
}
