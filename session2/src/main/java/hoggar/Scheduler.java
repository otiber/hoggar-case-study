package hoggar;

import java.util.Optional;

/** Interface of the class diagram (TD 6, C-4 (e)): Slurm in production, a fake in tests. */
public interface Scheduler {
    /** A reservation id, or empty if the scheduler refuses. */
    Optional<String> reserve(String nodeName, int gpus, Period period);

    void release(String reservationId);
}
