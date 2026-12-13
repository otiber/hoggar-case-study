package hoggar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/** CR-2: the weekly limit depends on the project kind, and the staff change it. */
class Cr2QuotaByKindTest {
    final QuotaTable limits = QuotaTable.defaults();
    final Teacher amrani = new Teacher("t1", "Dr. Amrani");
    final Student sara = new Student("s9", "Sara", limits);
    final Project thesis = new Project("Arabic LLM", ProjectKind.DOCTORAL, amrani, List.of(sara));
    final Project course = new Project("Lab 3", ProjectKind.COURSE, amrani, List.of(sara));
    final TestWorld.FakeScheduler scheduler = new TestWorld.FakeScheduler();
    final BookingService service = TestWorld.service(scheduler, new TestWorld.FakeMailer(), new TestWorld.FakeAuditLog());

    @Test
    void theDefaultLimitsAreThoseOfTheFactSheet() {
        assertEquals(40, limits.limitFor(ProjectKind.DOCTORAL));
        assertEquals(30, limits.limitFor(ProjectKind.MASTER));
        assertEquals(20, limits.limitFor(ProjectKind.FINAL_YEAR));
        assertEquals(10, limits.limitFor(ProjectKind.COURSE));
    }

    @Test
    void aStudentHasOneQuotaPerKindAndPerWeek() {
        Quota doctoral = sara.quotaFor(MONDAY, ProjectKind.DOCTORAL).orElseThrow();
        Quota courses = sara.quotaFor(MONDAY, ProjectKind.COURSE).orElseThrow();
        assertNotSame(doctoral, courses);
        assertEquals(40, doctoral.limit());
        assertEquals(10, courses.limit());
    }

    @Test
    void aDoctoralStudentBooks32HoursWithoutApproval() {
        Node node = new Node("node1");
        BookingResult r = service.book(sara, thesis, node, 4, period(8));          // 32 <= 40
        assertEquals(Outcome.CONFIRMED, r.outcome());
        assertEquals(32, sara.quotaFor(MONDAY, ProjectKind.DOCTORAL).orElseThrow().charged());
    }

    @Test
    void theCourseQuotaIsSeparateAndSmaller() {
        Node node = new Node("node1");
        service.book(sara, thesis, node, 4, period(8));                             // doctoral quota
        BookingResult r = service.book(sara, course, new Node("node2"), 2, period(6));   // 12 > 10
        assertEquals(Outcome.PENDING_APPROVAL, r.outcome());
    }

    @Test
    void aNewLimitAppliesFromTheNextWeekNotToTheCurrentOne() {
        Quota thisWeek = sara.quotaFor(MONDAY, ProjectKind.COURSE).orElseThrow();
        limits.setLimit(ProjectKind.COURSE, 15);
        assertEquals(10, thisWeek.limit());
        assertEquals(15, sara.quotaFor(MONDAY.plusDays(7), ProjectKind.COURSE).orElseThrow().limit());
    }

    @Test
    void aLimitCannotBeNegative() {
        assertThrows(IllegalArgumentException.class, () -> limits.setLimit(ProjectKind.MASTER, -1));
    }
}
