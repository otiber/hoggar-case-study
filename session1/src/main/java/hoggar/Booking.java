package hoggar;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Part 2 (constructor, getters) and Part 4 (transitions).
 * Who may create a Booking? Read the class diagram (and TD 6, C-3 (e)) first.
 * An event not allowed in the current state throws IllegalTransitionException.
 */
public class Booking {

    Booking(Node node, User user, Project project, int gpus, Period period) { throw new UnsupportedOperationException("TODO"); }

    public Node node() { throw new UnsupportedOperationException("TODO"); }
    public User user() { throw new UnsupportedOperationException("TODO"); }
    public Project project() { throw new UnsupportedOperationException("TODO"); }
    public int gpus() { throw new UnsupportedOperationException("TODO"); }
    public Period period() { throw new UnsupportedOperationException("TODO"); }
    public BookingStatus status() { throw new UnsupportedOperationException("TODO"); }
    /** Empty until confirmed. */
    public Optional<String> reservationId() { throw new UnsupportedOperationException("TODO"); }
    /** Empty until completed. */
    public Optional<Double> usedGpuHours() { throw new UnsupportedOperationException("TODO"); }

    /** gpus x hours of the period. */
    public int gpuHours() { throw new UnsupportedOperationException("TODO"); }
    public boolean isActive() { throw new UnsupportedOperationException("TODO"); }

    // --- Part 4: one method per event of the state machine -----------------
    public void awaitApproval() { throw new UnsupportedOperationException("TODO"); }
    public void confirm(String reservationId) { throw new UnsupportedOperationException("TODO"); }
    public void reject() { throw new UnsupportedOperationException("TODO"); }
    public void expire() { throw new UnsupportedOperationException("TODO"); }
    /** Guard on Confirmed -> Cancelled: at least 1 h before the start (S9). */
    public void cancel(LocalDateTime now) { throw new UnsupportedOperationException("TODO"); }
    public void start() { throw new UnsupportedOperationException("TODO"); }
    public void markNoShow() { throw new UnsupportedOperationException("TODO"); }
    public void complete(double usedGpuHours) { throw new UnsupportedOperationException("TODO"); }
}
