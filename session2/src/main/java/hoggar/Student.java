package hoggar;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Student extends User {
    private final String level;
    private final Map<LocalDate, Quota> quotas = new HashMap<>();   // composition 1 -- 0..*

    public Student(String id, String name) { this(id, name, ""); }

    public Student(String id, String name, String level) {
        super(id, name);
        this.level = level;
    }

    public String level() { return level; }

    /** The quota week runs from Sunday to Saturday (TD 6 fact sheet). */
    public static LocalDate weekStart(LocalDate day) {
        return day.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
    }

    @Override
    public Optional<Quota> quotaFor(LocalDate day) {
        // the whole controls the creation of its parts
        return Optional.of(quotas.computeIfAbsent(weekStart(day), start -> new Quota(start, 20)));
    }
}
