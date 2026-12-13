package hoggar;

import java.util.EnumMap;
import java.util.Map;

/**
 * CR-2: the weekly limit of each project kind. The limits are data, not code: the staff
 * change them each semester, so a new limit is a call to setLimit, not a new class.
 */
public class QuotaTable {
    private final Map<ProjectKind, Integer> limits = new EnumMap<>(ProjectKind.class);

    /** The limits of the client's fact sheet (TD 9): doctoral 40, master's 30, final-year 20, course 10. */
    public static QuotaTable defaults() {
        QuotaTable table = new QuotaTable();
        table.setLimit(ProjectKind.DOCTORAL, 40);
        table.setLimit(ProjectKind.MASTER, 30);
        table.setLimit(ProjectKind.FINAL_YEAR, 20);
        table.setLimit(ProjectKind.COURSE, 10);
        return table;
    }

    public synchronized int limitFor(ProjectKind kind) {
        Integer limit = limits.get(kind);
        if (limit == null) throw new IllegalStateException("no weekly limit for " + kind);
        return limit;
    }

    public synchronized void setLimit(ProjectKind kind, int hours) {
        if (hours < 0) throw new IllegalArgumentException("a limit cannot be negative");
        limits.put(kind, hours);
    }
}
