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
     * The quota of the week of {@code day}, or empty for a user without quota.
     * Polymorphism instead of "if (user instanceof Student)" in the callers.
     */
    public abstract Optional<Quota> quotaFor(LocalDate day);
}
