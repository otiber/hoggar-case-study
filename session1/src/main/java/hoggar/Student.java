package hoggar;

import java.time.LocalDate;

/** Part 1. */
public class Student extends User {

    public Student(String id, String name) { this(id, name, ""); }

    public Student(String id, String name, String level) {
        super(id, name);
        // TODO
    }

    /** The Sunday on or before {@code day} (the quota week runs Sunday to Saturday). */
    public static LocalDate weekStart(LocalDate day) { throw new UnsupportedOperationException("TODO"); }
}
