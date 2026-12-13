package hoggar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/** CR-4: every decision on a booking reaches the audit log. */
class Cr4AuditTest {
    final TestWorld w = new TestWorld();
    final FakeScheduler scheduler = new FakeScheduler();
    final FakeAuditLog audit = new FakeAuditLog();
    final BookingService service = TestWorld.service(scheduler, new FakeMailer(), audit);

    @Test
    void confirmedPendingRefusedAndCancelledAreRecorded() {
        Booking b = service.book(w.amina, w.project, w.node, 1, period(2)).booking().orElseThrow();
        service.book(w.amina, w.project, w.node, 1, period(13, MONDAY_10H.plusDays(1)));
        scheduler.refuse = true;
        service.book(w.yacine, w.project, w.node, 1, period(1));
        service.cancel(b, MONDAY_10H.minusHours(2));
        assertEquals(List.of("CONFIRMED", "PENDING_APPROVAL", "REFUSED", "CANCELLED"), audit.entries);
    }

    @Test
    void anAttemptThatCreatesNoBookingIsNotRecorded() {
        service.book(w.outsider, w.project, w.node, 1, period(1));
        service.book(w.amina, w.project, w.node, 4, period(2));
        service.book(w.yacine, w.project, w.node, 1, period(1));                     // no free GPUs
        assertEquals(List.of("CONFIRMED"), audit.entries);
    }

    @Test
    void aRefusedCancellationIsNotRecorded() {
        Booking b = service.book(w.amina, w.project, w.node, 1, period(2)).booking().orElseThrow();
        assertThrows(IllegalTransitionException.class, () -> service.cancel(b, MONDAY_10H.minusMinutes(10)));
        assertEquals(List.of("CONFIRMED"), audit.entries);
    }
}
