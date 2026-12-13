package hoggar;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** A node knows its bookings: navigable Node -> Booking and Booking -> Node. */
public class Node {
    private final String name;
    private final int gpuCount;
    private NodeStatus status = NodeStatus.AVAILABLE;
    private final List<Booking> bookings = new ArrayList<>();

    public Node(String name) { this(name, 4); }

    public Node(String name, int gpuCount) {
        if (gpuCount < 1) throw new IllegalArgumentException("a node has at least one GPU");
        this.name = name;
        this.gpuCount = gpuCount;
    }

    public String name() { return name; }
    public int gpuCount() { return gpuCount; }
    public NodeStatus status() { return status; }

    public synchronized List<Booking> bookings() { return List.copyOf(bookings); }

    public synchronized void setMaintenance(boolean on) {
        status = on ? NodeStatus.MAINTENANCE : NodeStatus.AVAILABLE;
    }

    /** GPUs free during the whole period: capacity minus the peak use. */
    public synchronized int freeGpus(Period period) {
        List<Booking> active = bookings.stream()
                .filter(b -> b.isActive() && b.period().overlaps(period)).toList();
        // Use only increases at a booking start, so the peak is at one of these moments.
        List<LocalDateTime> moments = new ArrayList<>();
        moments.add(period.start());
        active.stream().map(b -> b.period().start()).filter(period::contains).forEach(moments::add);
        int peak = moments.stream()
                .mapToInt(m -> active.stream().filter(b -> b.period().contains(m)).mapToInt(Booking::gpus).sum())
                .max().orElse(0);
        return gpuCount - peak;
    }

    /** Check and create in ONE step (TD 6, C-3 (e)): the booking, or empty. */
    public synchronized Optional<Booking> hold(User user, Project project, int gpus, Period period) {
        if (gpus < 1 || gpus > gpuCount) {
            throw new IllegalArgumentException("one to four GPUs of the same node (R-1)");
        }
        if (status == NodeStatus.MAINTENANCE || freeGpus(period) < gpus) {
            return Optional.empty();
        }
        Booking booking = new Booking(this, user, project, gpus, period);
        bookings.add(booking);
        return Optional.of(booking);
    }
}
