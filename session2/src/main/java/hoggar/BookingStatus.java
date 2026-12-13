package hoggar;

/** The nine states of the booking state machine (TD 6, P-1). */
public enum BookingStatus {
    REQUESTED, PENDING_APPROVAL, CONFIRMED, IN_PROGRESS, COMPLETED,
    CANCELLED, REFUSED, EXPIRED, NO_SHOW;

    /** States in which the booking occupies its GPUs. */
    public boolean isActive() {
        return this == REQUESTED || this == PENDING_APPROVAL || this == CONFIRMED || this == IN_PROGRESS;
    }
}
