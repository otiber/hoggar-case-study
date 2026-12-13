package hoggar;

import java.util.List;
import java.util.Optional;

/** Part 2. */
public class Node {

    public Node(String name) { this(name, 4); }

    public Node(String name, int gpuCount) { throw new UnsupportedOperationException("TODO"); }

    public String name() { throw new UnsupportedOperationException("TODO"); }
    public int gpuCount() { throw new UnsupportedOperationException("TODO"); }
    public NodeStatus status() { throw new UnsupportedOperationException("TODO"); }

    /** The bookings of this node. A caller must not be able to change them. */
    public List<Booking> bookings() { throw new UnsupportedOperationException("TODO"); }

    public void setMaintenance(boolean on) { throw new UnsupportedOperationException("TODO"); }

    /** GPUs free during the WHOLE period, counting only active bookings. Hint: use only increases when a booking starts. */
    public int freeGpus(Period period) { throw new UnsupportedOperationException("TODO"); }

    /**
     * Check and create in ONE step (TD 6, C-3 (e)).
     * Throws IllegalArgumentException unless 1 <= gpus <= gpuCount (R-1).
     * Empty if the node is in maintenance or has fewer free GPUs than asked;
     * otherwise creates a Requested booking, records it and returns it.
     * Two requests may arrive at the same moment (S2): OptionalThreadsTest checks it.
     */
    public Optional<Booking> hold(User user, Project project, int gpus, Period period) { throw new UnsupportedOperationException("TODO"); }
}
