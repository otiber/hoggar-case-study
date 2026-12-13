package hoggar;

import java.time.LocalDate;
import java.util.Optional;

/** Part 1. Read the class diagram: how is User written there? */
public class User {

    protected User(String id, String name) { throw new UnsupportedOperationException("TODO"); }

    public String id() { throw new UnsupportedOperationException("TODO"); }
    public String name() { throw new UnsupportedOperationException("TODO"); }

    /** The quota of the week of {@code day}, or empty for a user without quota. Who answers? */
    public Optional<Quota> quotaFor(LocalDate day) { throw new UnsupportedOperationException("TODO"); }
}
