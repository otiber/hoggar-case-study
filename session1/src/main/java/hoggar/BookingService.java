package hoggar;

import java.time.LocalDateTime;

/** Part 3: the body of book() is the UC-1 sequence diagram of TD 6. */
public class BookingService {
    static final int MAX_HOURS_WITHOUT_APPROVAL = 12;      // R-4 (S7)

    public BookingService(Scheduler scheduler, Mailer mailer) { throw new UnsupportedOperationException("TODO"); }

    /** Translate the sequence diagram message by message; one comment per message. */
    public BookingResult book(User user, Project project, Node node, int gpus, Period period) { throw new UnsupportedOperationException("TODO"); }

    /**
     * Part 5 (S9): cancel; if the booking was confirmed, return the hours to the quota
     * and release the reservation. Too late: nothing changes.
     */
    public void cancel(Booking booking, LocalDateTime now) { throw new UnsupportedOperationException("TODO"); }
}
