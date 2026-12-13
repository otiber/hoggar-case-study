package hoggar;

import java.util.Optional;

/** The reply of book(): an outcome, and the booking when one was created. */
public record BookingResult(Outcome outcome, Optional<Booking> booking) {
    static BookingResult of(Outcome outcome) { return new BookingResult(outcome, Optional.empty()); }
    static BookingResult of(Outcome outcome, Booking b) { return new BookingResult(outcome, Optional.of(b)); }
}
