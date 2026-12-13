package hoggar;

import java.time.LocalDate;
import java.util.Optional;

/** Abstract: the class diagram writes it in italics, {abstract}. */
public abstract class User {
    private final String id;
    private final String name;

    protected User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String id() { return id; }
    public String name() { return name; }

    /**
     * The quota of the week of {@code day} for projects of this {@code kind}, or empty for a
     * user without quota. CR-2: a student has one quota per week and per project kind.
     */
    public abstract Optional<Quota> quotaFor(LocalDate day, ProjectKind kind);
}
