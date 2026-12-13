package hoggar;

import org.junit.jupiter.api.Test;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * CR-4: the central audit log (DIP). Your tests.
 *
 * Acceptance criteria:
 *   Each booking confirmed, sent for approval, refused by the scheduler or cancelled
 *   produces one audit entry (decision, user id, project, node, GPUs, start).
 *   An attempt that creates no booking (not a member, no free GPUs) and a refused
 *   cancellation produce no entry.
 *   Tests run without network. In production the entry goes to the school's audit
 *   service over HTTP (a stand-in that prints is enough today).
 *   Exactly one place in the code creates the concrete scheduler, mailer and audit log.
 *
 * One test per criterion at least. Name each test after the rule it checks.
 */
class Cr4AuditTest {

    // TODO
}
