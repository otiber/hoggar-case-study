package hoggar;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/** CR-3: what the mobile app can ask, and nothing more. */
class Cr3QueriesTest {
    final TestWorld w = new TestWorld();
    final BookingQueries queries = new ClusterQueries(new Cluster(List.of(w.node)));
    final BookingService service = TestWorld.service(new FakeScheduler(), new FakeMailer(), new FakeAuditLog());

    @Test
    void aStudentSeesOnlyTheirOwnBookingsInTimeOrder() {
        service.book(w.amina, w.project, w.node, 1, period(1, MONDAY_10H.plusDays(1)));
        service.book(w.yacine, w.project, w.node, 1, period(1));
        service.book(w.amina, w.project, w.node, 2, period(2));
        List<BookingView> mine = queries.bookingsOf(w.amina);
        assertEquals(2, mine.size());
        assertEquals(MONDAY_10H, mine.get(0).period().start());
        assertEquals(new BookingView("node3", "Arabic ASR", 2, period(2), BookingStatus.CONFIRMED), mine.get(0));
    }

    @Test
    void theRemainingQuotaIsThatOfTheProjectKind() {
        service.book(w.amina, w.project, w.node, 2, period(4));                     // 8 of 20
        assertEquals(Optional.of(12), queries.remainingQuota(w.amina, w.project, MONDAY));
        assertEquals(Optional.empty(), queries.remainingQuota(w.teacher, w.project, MONDAY));
    }

    @Test
    void aViewIsASnapshotNotALiveBooking() {
        Booking b = service.book(w.amina, w.project, w.node, 2, period(4)).booking().orElseThrow();
        BookingView before = queries.bookingsOf(w.amina).get(0);
        service.cancel(b, MONDAY_10H.minusHours(2));
        assertEquals(BookingStatus.CONFIRMED, before.status());
        assertEquals(BookingStatus.CANCELLED, queries.bookingsOf(w.amina).get(0).status());
    }

    @Test
    void anOutsiderCannotAskForAProjectQuota() {
        assertThrows(IllegalArgumentException.class, () -> queries.remainingQuota(w.outsider, w.project, MONDAY));
    }
}
