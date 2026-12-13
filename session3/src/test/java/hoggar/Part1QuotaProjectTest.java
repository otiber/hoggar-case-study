package hoggar;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static hoggar.TestWorld.MONDAY;
import static org.junit.jupiter.api.Assertions.*;

/** Part 1 (given): Quota, Student, Teacher, Project. */
class Part1QuotaProjectTest {

    @Test
    void quotaStartsFullAndDeducts() {
        Quota q = new Quota(LocalDate.of(2026, 12, 6), 20);
        assertEquals(20, q.remaining());
        q.deduct(8);
        assertEquals(12, q.remaining());
        assertEquals(8, q.charged());
    }

    @Test
    void quotaMayBeExceededAfterApprovalButRemainingNeverNegative() {
        Quota q = new Quota(LocalDate.of(2026, 12, 6), 20);
        q.deduct(30);
        assertEquals(30, q.charged());
        assertEquals(0, q.remaining());
    }

    @Test
    void refundNeverGoesBelowZero() {
        Quota q = new Quota(LocalDate.of(2026, 12, 6), 20);
        q.deduct(4);
        q.refund(10);
        assertEquals(0, q.charged());
    }

    @Test
    void weekStartsOnSunday() {
        LocalDate sunday = LocalDate.of(2026, 12, 6);
        assertEquals(sunday, Student.weekStart(LocalDate.of(2026, 12, 7)));
        assertEquals(sunday, Student.weekStart(sunday));
        assertEquals(sunday, Student.weekStart(LocalDate.of(2026, 12, 12)));
    }

    @Test
    void aStudentHasOneQuotaPerWeekCreatedOnDemand() {
        Student s = new Student("s1", "Amina");
        Quota monday = s.quotaFor(MONDAY, ProjectKind.FINAL_YEAR).orElseThrow();
        assertSame(monday, s.quotaFor(MONDAY.plusDays(4), ProjectKind.FINAL_YEAR).orElseThrow());
        assertNotSame(monday, s.quotaFor(MONDAY.plusDays(7), ProjectKind.FINAL_YEAR).orElseThrow());
    }

    @Test
    void aTeacherHasNoQuota() {
        assertTrue(new Teacher("t1", "Dr. Amrani").quotaFor(MONDAY, ProjectKind.FINAL_YEAR).isEmpty());
    }

    @Test
    void aProjectNeedsAtLeastOneStudent() {
        assertThrows(IllegalArgumentException.class,
                () -> new Project("Empty", ProjectKind.COURSE, new Teacher("t1", "Dr. Amrani"), List.of()));
    }

    @Test
    void membersAreTheStudentsAndTheSupervisor() {
        TestWorld w = new TestWorld();
        assertTrue(w.project.isMember(w.amina));
        assertTrue(w.project.isMember(w.teacher));
        assertFalse(w.project.isMember(w.outsider));
    }

    @Test
    void theStudentsOfAProjectCannotBeChangedFromOutside() {
        TestWorld w = new TestWorld();
        try {
            w.project.students().add(w.outsider);   // a read-only view refuses; a copy accepts
        } catch (UnsupportedOperationException refused) {
            // fine
        }
        assertFalse(w.project.isMember(w.outsider));
    }
}
