package hoggar;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/** CR-3 (ISP): the two questions the mobile app asks, and nothing else. */
public interface BookingQueries {
    /** The bookings of this user, by start time. */
    List<BookingView> bookingsOf(User user);

    /** The GPU-hours left this week for this project's kind; empty for a user without quota. */
    Optional<Integer> remainingQuota(User user, Project project, LocalDate day);
}
