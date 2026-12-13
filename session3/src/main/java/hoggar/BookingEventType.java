package hoggar;

/** What happened to a booking: the entries of the audit log (CR-4). */
public enum BookingEventType { CONFIRMED, PENDING_APPROVAL, REFUSED, CANCELLED }
