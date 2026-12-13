package hoggar;

import java.time.LocalDate;

/** Part of a Student (composition): created by Student.quotaFor, never alone. */
public class Quota {
    private final LocalDate weekStart;
    private final int limit;
    private int charged;          // hours booked, not hours used (TD 6, C-4)

    Quota(LocalDate weekStart, int limit) {     // package-private: only Student creates quotas
        if (limit < 0) throw new IllegalArgumentException("a limit cannot be negative");
        this.weekStart = weekStart;
        this.limit = limit;
    }

    public LocalDate weekStart() { return weekStart; }
    public int limit() { return limit; }
    public int charged() { return charged; }

    public int remaining() {
        return Math.max(0, limit - charged);
    }

    public void deduct(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("hours must be positive");
        charged += hours;                       // may exceed the limit when approved (S7)
    }

    public void refund(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("hours must be positive");
        charged = Math.max(0, charged - hours); // S9
    }
}
