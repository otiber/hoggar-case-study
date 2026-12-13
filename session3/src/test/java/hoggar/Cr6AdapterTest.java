package hoggar;

import org.junit.jupiter.api.Test;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * CR-6: the Tassili cluster. Your tests.
 *
 * Acceptance criteria:
 *   Nodes tassili-a and tassili-b (8 GPUs each) are reserved through the vendor library
 *   tassili.client, which you cannot modify.
 *   Times in the library are Instants; Hoggar's are local times in Algiers.
 *   A full machine (CapacityException) is a refusal, as with Slurm.
 *   Cancelling a booking releases its Tassili ticket.
 *   BookingService is not modified; Hoggar nodes still go to Slurm.
 *
 * One test per criterion at least. Name each test after the rule it checks.
 */
class Cr6AdapterTest {

    // TODO
}
