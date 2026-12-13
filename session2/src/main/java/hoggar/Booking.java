package hoggar;

import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;

import static hoggar.BookingStatus.*;

/**
 * Created only by Node.hold (package-private constructor): the node checks and
 * creates in one step. No setters: the state changes only through the transitions
 * of the state machine (TD 6, P-1).
 */
public class Booking {
    private final Node node;
    private final User user;
    private final Project project;
    private final int gpus;
    private final Period period;
    private BookingStatus status = REQUESTED;
    private String reservationId;        // [0..1]
    private Double usedGpuHours;         // [0..1]

    Booking(Node node, User user, Project project, int gpus, Period period) {
        this.node = node;
        this.user = user;
        this.project = project;
        this.gpus = gpus;
        this.period = period;
    }

    public Node node() { return node; }
    public User user() { return user; }
    public Project project() { return project; }
    public int gpus() { return gpus; }
    public Period period() { return period; }
    public BookingStatus status() { return status; }
    public Optional<String> reservationId() { return Optional.ofNullable(reservationId); }
    public Optional<Double> usedGpuHours() { return Optional.ofNullable(usedGpuHours); }

    public int gpuHours() { return gpus * period.hours(); }
    public boolean isActive() { return status.isActive(); }

    // --- transitions --------------------------------------------------------
    private void move(Set<BookingStatus> allowed, BookingStatus target) {
        if (!allowed.contains(status)) {
            throw new IllegalTransitionException(status + " -> " + target);
        }
        status = target;
    }

    public void awaitApproval() { move(EnumSet.of(REQUESTED), PENDING_APPROVAL); }

    public void confirm(String reservationId) {
        if (reservationId == null || reservationId.isBlank()) {
            throw new IllegalArgumentException("a confirmed booking has a reservation id");
        }
        move(EnumSet.of(REQUESTED, PENDING_APPROVAL), CONFIRMED);
        this.reservationId = reservationId;
    }

    public void reject() { move(EnumSet.of(REQUESTED, PENDING_APPROVAL), REFUSED); }

    public void expire() { move(EnumSet.of(PENDING_APPROVAL), EXPIRED); }

    public void cancel(LocalDateTime now) {
        // Guard of Confirmed -> Cancelled: [>= 1 h before] (S9)
        if (status == CONFIRMED && now.isAfter(period.start().minusHours(1))) {
            throw new IllegalTransitionException("a confirmed booking is cancelled at least 1 h before");
        }
        move(EnumSet.of(PENDING_APPROVAL, CONFIRMED), CANCELLED);
    }

    public void start() { move(EnumSet.of(CONFIRMED), IN_PROGRESS); }

    public void markNoShow() { move(EnumSet.of(IN_PROGRESS), NO_SHOW); }

    public void complete(double usedGpuHours) {
        if (usedGpuHours < 0) throw new IllegalArgumentException("used hours cannot be negative");
        move(EnumSet.of(IN_PROGRESS), COMPLETED);
        this.usedGpuHours = usedGpuHours;
    }
}
