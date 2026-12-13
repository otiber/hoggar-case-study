package hoggar;

/**
 * CR-4 (DIP): the domain declares what it needs; the school's audit service is one
 * implementation (hoggar.infra.HttpAuditLog), a fake is another.
 */
public interface AuditLog {
    void record(BookingEventType event, Booking booking);
}
