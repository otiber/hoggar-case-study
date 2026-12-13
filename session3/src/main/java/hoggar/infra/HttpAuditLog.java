package hoggar.infra;

import hoggar.AuditLog;
import hoggar.Booking;
import hoggar.BookingEventType;

import java.io.PrintStream;

/** Stand-in for the school's central audit service: prints the entry it would POST. */
public class HttpAuditLog implements AuditLog {
    private final String endpoint;
    private final PrintStream out;

    public HttpAuditLog(String endpoint, PrintStream out) {
        this.endpoint = endpoint;
        this.out = out;
    }

    @Override
    public void record(BookingEventType event, Booking b) {
        out.printf("[audit POST %s] %s user=%s project=%s node=%s gpus=%d start=%s%n",
                endpoint, event, b.user().id(), b.project().title(), b.node().name(),
                b.gpus(), b.period().start());
    }
}
