package hoggar.infra;

import hoggar.Period;
import hoggar.Scheduler;

import java.io.PrintStream;
import java.util.Optional;

/**
 * Stand-in for the Slurm client: it prints what it would send instead of calling the
 * cluster's head node. The real one would run "scontrol create reservation ...".
 */
public class SlurmScheduler implements Scheduler {
    private final String headNode;
    private final PrintStream out;
    private int next = 1;

    public SlurmScheduler(String headNode, PrintStream out) {
        this.headNode = headNode;
        this.out = out;
    }

    @Override
    public synchronized Optional<String> reserve(String nodeName, int gpus, Period period) {
        String id = "slurm-" + next++;
        out.printf("[slurm %s] reserve %s gpus=%d %s..%s -> %s%n",
                headNode, nodeName, gpus, period.start(), period.end(), id);
        return Optional.of(id);
    }

    @Override
    public void release(String reservationId) {
        out.printf("[slurm %s] release %s%n", headNode, reservationId);
    }
}
