package hoggar;

import java.time.LocalDateTime;

/**
 * Part 2. A UML data type. Decide how a data type becomes Java (see the mapping table):
 * you may change "class" to something else as long as the tests pass:
 * new Period(start, end), start(), end(), hours(), overlaps(), contains(), value equality.
 */
public final class Period {

    public Period(LocalDateTime start, LocalDateTime end) {
        // TODO: R-2 - a period ends after it starts and lasts a whole number of hours.
        throw new UnsupportedOperationException("TODO");
    }

    public LocalDateTime start() { throw new UnsupportedOperationException("TODO"); }
    public LocalDateTime end() { throw new UnsupportedOperationException("TODO"); }
    public int hours() { throw new UnsupportedOperationException("TODO"); }

    /** 10:00-12:00 and 12:00-14:00 do NOT overlap. */
    public boolean overlaps(Period other) { throw new UnsupportedOperationException("TODO"); }

    /** True if start <= moment < end. */
    public boolean contains(LocalDateTime moment) { throw new UnsupportedOperationException("TODO"); }
}
