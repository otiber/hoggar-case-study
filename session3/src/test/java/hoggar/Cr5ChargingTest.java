package hoggar;

import org.junit.jupiter.api.Test;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * CR-5: off-peak charging. Your tests.
 *
 * Acceptance criteria:
 *   An hour that starts between 22:00 and 06:00, or on a Friday or a Saturday, counts
 *   half; any other hour counts full. Charge = GPUs x counted hours, rounded up.
 *   The approval rule compares the charge with the remaining quota; more than 12 hours
 *   still needs approval.
 *   A cancellation refunds exactly what was charged.
 *   The staff can go back to the standard rule (every hour full) without editing
 *   BookingService.
 *
 * One test per criterion at least. Name each test after the rule it checks.
 */
class Cr5ChargingTest {

    // TODO
}
