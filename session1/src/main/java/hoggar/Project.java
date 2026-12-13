package hoggar;

import java.util.Collection;
import java.util.List;

/** Part 1. 1 supervisor, 1..* students (S5). */
public class Project {

    public Project(String title, ProjectKind kind, Teacher supervisor, Collection<Student> students) { throw new UnsupportedOperationException("TODO"); }

    public String title() { throw new UnsupportedOperationException("TODO"); }
    public ProjectKind kind() { throw new UnsupportedOperationException("TODO"); }
    public Teacher supervisor() { throw new UnsupportedOperationException("TODO"); }

    /** The students. A caller must not be able to add one through this list. */
    public List<Student> students() { throw new UnsupportedOperationException("TODO"); }

    public void addStudent(Student student) { throw new UnsupportedOperationException("TODO"); }

    /** R-7: the members are the students and the supervisor. */
    public boolean isMember(User user) { throw new UnsupportedOperationException("TODO"); }
}
