package hoggar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/** Part 5 (written by the students): one test per extension of UC-1 and per rule. Reference. */
class Part5MineTest {
    final TestWorld w = new TestWorld();
    final FakeScheduler scheduler = new FakeScheduler();
    final FakeMailer mailer = new FakeMailer();
    final FakeAuditLog audit = new FakeAuditLog();
    final BookingService service = TestWorld.service(scheduler, mailer, audit);

    @Test
    void overTheQuotaTheSupervisorMustApprove() {                    // extension 3b, S7
        BookingResult result = service.book(w.amina, w.project, w.node, 4, period(6));   // 24 > 20
        assertEquals(Outcome.PENDING_APPROVAL, result.outcome());
        assertEquals(BookingStatus.PENDING_APPROVAL, result.booking().orElseThrow().status());
        assertTrue(scheduler.reserved.isEmpty());                    // nothing reserved yet
        assertEquals(List.of("supervisor"), mailer.sent);
        assertEquals(0, w.amina.quotaFor(MONDAY, ProjectKind.FINAL_YEAR).orElseThrow().charged());
    }

    @Test
    void moreThanTwelveHoursNeedsApprovalEvenWithinQuota() {        // S7
        assertEquals(Outcome.PENDING_APPROVAL,
                service.book(w.amina, w.project, w.node, 1, period(13)).outcome());
    }

    @Test
    void theRemainingQuotaDecidesNotTheLimit() {
        service.book(w.amina, w.project, w.node, 2, period(8));     // 16 charged
        BookingResult result = service.book(w.amina, w.project, w.node, 2, period(4, MONDAY_10H.plusDays(1)));
        assertEquals(Outcome.PENDING_APPROVAL, result.outcome());   // 8 > 4 remaining
    }

    @Test
    void aTeacherBooksLongWithoutQuotaOrApproval() {                // S6, fact sheet
        assertEquals(Outcome.CONFIRMED,
                service.book(w.teacher, w.project, w.node, 4, period(16)).outcome());
    }

    @Test
    void anOutsiderCannotBookForTheProject() {                      // R-7
        assertEquals(Outcome.NOT_A_MEMBER,
                service.book(w.outsider, w.project, w.node, 1, period(1)).outcome());
        assertTrue(w.node.bookings().isEmpty());
    }

    @Test
    void cancellingReturnsTheHoursAndReleasesTheReservation() {    // S9
        Booking b = service.book(w.amina, w.project, w.node, 2, period(4)).booking().orElseThrow();
        service.cancel(b, MONDAY_10H.minusHours(3));
        assertEquals(0, w.amina.quotaFor(MONDAY, ProjectKind.FINAL_YEAR).orElseThrow().charged());
        assertEquals(List.of("slurm-1"), scheduler.released);
    }

    @Test
    void cancellingTooLateChangesNothing() {
        Booking b = service.book(w.amina, w.project, w.node, 2, period(4)).booking().orElseThrow();
        assertThrows(IllegalTransitionException.class, () -> service.cancel(b, MONDAY_10H.minusMinutes(30)));
        assertEquals(8, w.amina.quotaFor(MONDAY, ProjectKind.FINAL_YEAR).orElseThrow().charged());
        assertTrue(scheduler.released.isEmpty());
    }
}
