package hoggar;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Student extends User {
    private record Week(LocalDate start, ProjectKind kind) { }

    private final String level;
    private final QuotaTable limits;                         // shared, owned by the staff
    private final Map<Week, Quota> quotas = new HashMap<>(); // composition 1 -- 0..*

    public Student(String id, String name) { this(id, name, "", QuotaTable.defaults()); }

    public Student(String id, String name, QuotaTable limits) { this(id, name, "", limits); }

    public Student(String id, String name, String level, QuotaTable limits) {
        super(id, name);
        this.level = level;
        this.limits = limits;
    }

    public String level() { return level; }

    /** The quota week runs from Sunday to Saturday (TD 6 fact sheet). */
    public static LocalDate weekStart(LocalDate day) {
        return day.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
    }

    /**
     * The limit is read when the quota of a week is created: a change of the table applies
     * to the weeks that have not started yet (decision recorded in decisions.md).
     */
    @Override
    public Optional<Quota> quotaFor(LocalDate day, ProjectKind kind) {
        Week week = new Week(weekStart(day), kind);
        return Optional.of(quotas.computeIfAbsent(week, w -> new Quota(w.start(), limits.limitFor(kind))));
    }
}
