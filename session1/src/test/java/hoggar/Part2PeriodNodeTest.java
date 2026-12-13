package hoggar;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static hoggar.TestWorld.MONDAY_10H;
import static hoggar.TestWorld.period;
import static org.junit.jupiter.api.Assertions.*;

/** Part 2 (given): Period (a data type) and Node.hold (check and create in one step). */
class Part2PeriodNodeTest {

    @Test
    void periodCountsWholeHours() {
        assertEquals(4, period(4).hours());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -60, 90})
    void anInvalidPeriodCannotBeCreated(int minutes) {
        assertThrows(IllegalArgumentException.class,
                () -> new Period(MONDAY_10H, MONDAY_10H.plusMinutes(minutes)));
    }

    @Test
    void periodsAreEqualByValue() {
        assertEquals(period(4), period(4));
        assertEquals(period(4).hashCode(), period(4).hashCode());
    }

    @Test
    void touchingPeriodsDoNotOverlap() {
        Period first = period(2);                              // 10:00-12:00
        Period second = period(2, MONDAY_10H.plusHours(2));    // 12:00-14:00
        assertFalse(first.overlaps(second));
        assertTrue(first.overlaps(period(3)));
    }

    @Test
    void holdCreatesARequestedBookingKnownByTheNode() {
        TestWorld w = new TestWorld();
        Booking b = w.node.hold(w.amina, w.project, 2, period(4)).orElseThrow();
        assertEquals(BookingStatus.REQUESTED, b.status());
        assertTrue(w.node.bookings().contains(b));
        assertSame(w.node, b.node());
    }

    /** The logic of S2: the second request for the same GPUs gets nothing. */
    @Test
    void theLastGpusCannotBeHeldTwice() {
        TestWorld w = new TestWorld();
        assertTrue(w.node.hold(w.amina, w.project, 2, period(4)).isPresent());
        assertTrue(w.node.hold(w.yacine, w.project, 2, period(4)).isPresent());
        assertTrue(w.node.hold(w.amina, w.project, 2, period(4)).isEmpty());   // 0 free GPUs
        assertTrue(w.node.hold(w.amina, w.project, 1, period(2)).isEmpty());
    }

    @Test
    void gpusAreFreeAgainAfterThePeriod() {
        TestWorld w = new TestWorld();
        w.node.hold(w.amina, w.project, 4, period(2));
        assertTrue(w.node.hold(w.yacine, w.project, 4, period(2, MONDAY_10H.plusHours(2))).isPresent());
    }

    @Test
    void aNodeInMaintenanceHoldsNothing() {
        TestWorld w = new TestWorld();
        w.node.setMaintenance(true);
        assertTrue(w.node.hold(w.amina, w.project, 1, period(1)).isEmpty());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 5})
    void oneToFourGpus(int gpus) {
        TestWorld w = new TestWorld();
        assertThrows(IllegalArgumentException.class, () -> w.node.hold(w.amina, w.project, gpus, period(1)));
    }

    @Test
    void theBookingsOfANodeCannotBeChangedFromOutside() {
        TestWorld w = new TestWorld();
        w.node.hold(w.amina, w.project, 1, period(1));
        try {
            w.node.bookings().clear();               // a read-only view refuses; a copy accepts
        } catch (UnsupportedOperationException refused) {
            // fine
        }
        assertEquals(1, w.node.bookings().size());
    }
}
