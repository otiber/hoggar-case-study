package hoggar;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/** 1 supervisor, 1..* students (S5). Navigable from Project only. */
public class Project {
    private final String title;
    private final ProjectKind kind;
    private final Teacher supervisor;
    private final List<Student> students;

    public Project(String title, ProjectKind kind, Teacher supervisor, Collection<Student> students) {
        if (students.isEmpty()) {
            throw new IllegalArgumentException("a project has at least one student (1..*)");
        }
        this.title = title;
        this.kind = kind;
        this.supervisor = supervisor;
        this.students = new ArrayList<>(students);   // our own copy
    }

    public String title() { return title; }
    public ProjectKind kind() { return kind; }
    public Teacher supervisor() { return supervisor; }

    /** A read-only view: callers cannot change the members. */
    public List<Student> students() { return List.copyOf(students); }

    public void addStudent(Student student) {
        if (!students.contains(student)) students.add(student);
    }

    /** R-7: the members are the students and the supervisor. */
    public boolean isMember(User user) {
        return user == supervisor || students.contains(user);
    }
}
