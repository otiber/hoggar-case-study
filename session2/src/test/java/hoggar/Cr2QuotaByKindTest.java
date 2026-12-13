package hoggar;

import org.junit.jupiter.api.Test;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * CR-2: the quota depends on the project kind (OCP). Your tests.
 *
 * Acceptance criteria:
 *   Weekly limits: doctoral 40, master's 30, final-year 20, course 10 GPU-hours.
 *   A student has one quota per week and per project kind; a booking is charged to the
 *   quota of its project's kind.
 *   The staff change a limit at run time; the new limit applies from the next quota week,
 *   the quota of the current week keeps its limit. A negative limit is rejected.
 *
 * One test per criterion at least. Name each test after the rule it checks.
 */
class Cr2QuotaByKindTest {

    // TODO
}
