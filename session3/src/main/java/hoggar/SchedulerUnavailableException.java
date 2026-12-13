package hoggar;

/**
 * Part of the Scheduler contract (session 3): the scheduler could not be reached (time-out,
 * network). Different from a refusal, which is an empty reply: retrying a refusal is useless,
 * retrying an unavailability may succeed.
 */
public class SchedulerUnavailableException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public SchedulerUnavailableException(String message) { super(message); }
}
