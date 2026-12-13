package hoggar;

import org.junit.jupiter.api.Test;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * CR-7: retries and a call log. Your tests.
 *
 * Acceptance criteria:
 *   When the scheduler cannot be reached (SchedulerUnavailableException), try again, up
 *   to 3 attempts in total, waiting 200 ms then 400 ms. A refusal is never retried.
 *   Every call to a scheduler is logged: node, GPUs, result, duration in ms.
 *   Both apply to Slurm and to Tassili, and each can be switched on or off alone.
 *   Still unreachable after 3 attempts: the student is told to try later, nothing is
 *   charged, and the GPUs are free again.
 *   Helpers in TestWorld: FlakyScheduler, TickingClock.
 *
 * One test per criterion at least. Name each test after the rule it checks.
 */
class Cr7DecoratorTest {

    // TODO
}
