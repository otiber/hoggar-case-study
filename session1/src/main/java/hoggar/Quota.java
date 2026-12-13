package hoggar;

import java.time.LocalDate;

/**
 * Part 1. Weekly quota of a student: limit 20 GPU-hours (S4).
 * charged = GPU-hours booked this week; remaining() is never negative.
 * deduct(h) and refund(h) require h > 0; deduct may go over the limit (approved
 * bookings, S7); refund never takes charged below 0.
 * Who may create a Quota? Choose the visibility of the constructor accordingly.
 */
public class Quota {

    Quota(LocalDate weekStart, int limit) { throw new UnsupportedOperationException("TODO"); }

    public LocalDate weekStart() { throw new UnsupportedOperationException("TODO"); }
    public int limit() { throw new UnsupportedOperationException("TODO"); }
    public int charged() { throw new UnsupportedOperationException("TODO"); }
    public int remaining() { throw new UnsupportedOperationException("TODO"); }
    public void deduct(int hours) { throw new UnsupportedOperationException("TODO"); }
    public void refund(int hours) { throw new UnsupportedOperationException("TODO"); }
}
