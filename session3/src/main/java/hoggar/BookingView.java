package hoggar;

/**
 * CR-3: what the mobile app may see of a booking. A record of values, not the Booking itself:
 * a Booking has public transitions (cancel, confirm...), and the app must not reach them.
 */
public record BookingView(String node, String project, int gpus, Period period, BookingStatus status) {

    static BookingView of(Booking b) {
        return new BookingView(b.node().name(), b.project().title(), b.gpus(), b.period(), b.status());
    }
}
