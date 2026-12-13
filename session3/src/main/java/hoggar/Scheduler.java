package hoggar;

import java.util.Optional;

/**
 * Interface of the class diagram: Slurm or Kubernetes in production, a fake in tests.
 * Contract, for every implementation (LSP):
 *  - reserve returns a reservation id, or empty if the scheduler refuses;
 *  - release frees the GPUs of a reservation that reserve returned;
 *  - both may throw SchedulerUnavailableException if the scheduler cannot be reached.
 */
public interface Scheduler {
    Optional<String> reserve(String nodeName, int gpus, Period period);

    void release(String reservationId);
}
