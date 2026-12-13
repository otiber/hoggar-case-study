package hoggar;

import java.time.LocalDate;
import java.util.Optional;

public class Teacher extends User {
    private final String department;

    public Teacher(String id, String name) { this(id, name, ""); }

    public Teacher(String id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    public String department() { return department; }

    @Override
    public Optional<Quota> quotaFor(LocalDate day, ProjectKind kind) {
        return Optional.empty();                 // S6: teachers have no quota
    }
}
