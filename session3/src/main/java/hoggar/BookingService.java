package hoggar;

import java.time.LocalDateTime;
import java.util.Optional;

/** The body of book() is the UC-1 sequence diagram of TD 6. */
public class BookingService {
    static final int MAX_HOURS_WITHOUT_APPROVAL = 12;      // R-4 (S7)

    private final Scheduler scheduler;
    private final Mailer mailer;
    private final AuditLog audit;

    /** Received, not created: dependency injection. */
    public BookingService(Scheduler scheduler, Mailer mailer, AuditLog audit) {
        this.scheduler = scheduler;
        this.mailer = mailer;
        this.audit = audit;
    }

    public BookingResult book(User user, Project project, Node node, int gpus, Period period) {
        if (!project.isMember(user)) {                                   // R-7, precondition
            return BookingResult.of(Outcome.NOT_A_MEMBER);
        }
        Optional<Booking> held = node.hold(user, project, gpus, period); // message: hold(...)
        if (held.isEmpty()) {                                            // reply: "or nothing"
            return BookingResult.of(Outcome.NO_FREE_GPUS);
        }
        Booking booking = held.get();
        Optional<Quota> quota = quotaOf(booking);                        // remaining()
        if (needsApproval(booking, quota)) {                             // alt [else]
            booking.awaitApproval();
            mailer.notifySupervisor(booking);
            audit.record(BookingEventType.PENDING_APPROVAL, booking);
            return BookingResult.of(Outcome.PENDING_APPROVAL, booking);
        }
        Optional<String> reservationId = scheduler.reserve(node.name(), gpus, period);
        if (reservationId.isEmpty()) {                                   // nested alt [else]
            booking.reject();
            mailer.sendRefusal(booking);
            audit.record(BookingEventType.REFUSED, booking);
            return BookingResult.of(Outcome.REFUSED_BY_SCHEDULER, booking);
        }
        booking.confirm(reservationId.get());                            // [id received]
        quota.ifPresent(q -> q.deduct(booking.gpuHours()));
        mailer.sendConfirmation(booking);
        audit.record(BookingEventType.CONFIRMED, booking);
        return BookingResult.of(Outcome.CONFIRMED, booking);
    }

    public void cancel(Booking booking, LocalDateTime now) {
        boolean wasConfirmed = booking.status() == BookingStatus.CONFIRMED;
        booking.cancel(now);                                 // throws if the guard is false
        if (wasConfirmed) {
            quotaOf(booking).ifPresent(q -> q.refund(booking.gpuHours()));   // S9
            booking.reservationId().ifPresent(scheduler::release);
        }
        audit.record(BookingEventType.CANCELLED, booking);
    }

    /** CR-2: the quota of the week of the booking, for the kind of its project. */
    private static Optional<Quota> quotaOf(Booking booking) {
        return booking.user().quotaFor(booking.period().start().toLocalDate(), booking.project().kind());
    }

    private static boolean needsApproval(Booking booking, Optional<Quota> quota) {
        if (quota.isEmpty()) return false;                   // teachers: no quota, no approval
        return booking.period().hours() > MAX_HOURS_WITHOUT_APPROVAL
                || booking.gpuHours() > quota.get().remaining();
    }
}
