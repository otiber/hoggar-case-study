package hoggar;

import org.junit.jupiter.api.Test;

import static hoggar.BookingStatus.*;
import static hoggar.TestWorld.MONDAY_10H;
import static hoggar.TestWorld.period;
import static org.junit.jupiter.api.Assertions.*;

/** Part 4 (given): the state machine of a booking. */
class Part4StatesTest {
    final TestWorld w = new TestWorld();
    final Booking b = w.node.hold(w.amina, w.project, 2, period(4)).orElseThrow();

    @Test
    void requestedThenConfirmedRecordsTheReservation() {
        b.confirm("slurm-7");
        assertEquals(CONFIRMED, b.status());
        assertEquals("slurm-7", b.reservationId().orElseThrow());
    }

    @Test
    void aBookingCannotBeConfirmedTwice() {
        b.confirm("slurm-7");
        assertThrows(IllegalTransitionException.class, () -> b.confirm("slurm-8"));
    }

    @Test
    void aRefusedBookingStaysRefused() {
        b.reject();
        assertThrows(IllegalTransitionException.class, () -> b.confirm("slurm-7"));
    }

    @Test
    void cancelAConfirmedBookingAtLeastOneHourBefore() {
        b.confirm("slurm-7");
        b.cancel(MONDAY_10H.minusHours(1));
        assertEquals(CANCELLED, b.status());
    }

    @Test
    void cancelLessThanOneHourBeforeIsRefused() {
        b.confirm("slurm-7");
        assertThrows(IllegalTransitionException.class, () -> b.cancel(MONDAY_10H.minusMinutes(59)));
        assertEquals(CONFIRMED, b.status());
    }

    @Test
    void aNormalLifeRecordsTheHoursUsed() {
        b.confirm("slurm-7");
        b.start();
        b.complete(6.5);
        assertEquals(COMPLETED, b.status());
        assertEquals(6.5, b.usedGpuHours().orElseThrow());
    }

    @Test
    void onlyAPendingRequestExpires() {
        assertThrows(IllegalTransitionException.class, b::expire);
        b.awaitApproval();
        b.expire();
        assertEquals(EXPIRED, b.status());
    }

    @Test
    void aCancelledBookingFreesItsGpus() {
        Booking all = new TestWorld().node.hold(w.amina, w.project, 4, period(4)).orElseThrow();
        all.confirm("slurm-7");
        all.cancel(MONDAY_10H.minusHours(2));
        assertEquals(4, all.node().freeGpus(period(4)));
    }
}
