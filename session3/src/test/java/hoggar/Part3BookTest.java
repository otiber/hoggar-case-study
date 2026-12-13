package hoggar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/** Part 3 (given): BookingService.book follows the UC-1 sequence diagram. */
class Part3BookTest {
    final TestWorld w = new TestWorld();
    final FakeScheduler scheduler = new FakeScheduler();
    final FakeMailer mailer = new FakeMailer();
    final FakeAuditLog audit = new FakeAuditLog();
    final BookingService service = TestWorld.service(scheduler, mailer, audit);

    @Test
    void withinQuotaTheBookingIsConfirmedChargedAndAnnounced() {
        BookingResult result = service.book(w.amina, w.project, w.node, 2, period(4));
        assertEquals(Outcome.CONFIRMED, result.outcome());
        Booking b = result.booking().orElseThrow();
        assertEquals(BookingStatus.CONFIRMED, b.status());
        assertEquals("slurm-1", b.reservationId().orElseThrow());
        assertEquals(8, w.amina.quotaFor(MONDAY, ProjectKind.FINAL_YEAR).orElseThrow().charged());   // 2 GPUs x 4 h
        assertEquals(List.of("confirmation"), mailer.sent);
    }

    @Test
    void noFreeGpusMeansNoCallToTheScheduler() {
        service.book(w.amina, w.project, w.node, 4, period(4));
        BookingResult result = service.book(w.yacine, w.project, w.node, 1, period(4));
        assertEquals(Outcome.NO_FREE_GPUS, result.outcome());
        assertTrue(result.booking().isEmpty());
        assertEquals(1, scheduler.reserved.size());
    }

    @Test
    void aSchedulerRefusalRefusesTheBookingAndChargesNothing() {
        scheduler.refuse = true;
        BookingResult result = service.book(w.amina, w.project, w.node, 2, period(4));
        assertEquals(Outcome.REFUSED_BY_SCHEDULER, result.outcome());
        assertEquals(BookingStatus.REFUSED, result.booking().orElseThrow().status());
        assertEquals(0, w.amina.quotaFor(MONDAY, ProjectKind.FINAL_YEAR).orElseThrow().charged());
        assertEquals(List.of("refusal"), mailer.sent);
        assertEquals(4, w.node.freeGpus(period(4)));                 // the hold is released
    }
}
