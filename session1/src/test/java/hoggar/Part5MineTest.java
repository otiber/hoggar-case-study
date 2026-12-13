package hoggar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Part 5 (yours): one test per extension of UC-1 and per rule that Parts 1-4 do not test.
 * Write at least these six, in the style of Part3BookTest (Arrange, Act, Assert):
 *
 *  1. over the remaining quota -> PENDING_APPROVAL, supervisor notified, nothing reserved,
 *     nothing charged                                                (extension 3b, S7)
 *  2. more than 12 hours -> PENDING_APPROVAL even within the quota  (S7)
 *  3. the REMAINING quota decides, not the limit (book 16 GPU-hours, then 8 more)
 *  4. a teacher books 4 GPUs for 16 hours -> CONFIRMED              (S6)
 *  5. an outsider -> NOT_A_MEMBER, and the node has no booking      (R-7)
 *  6. cancel 3 h before -> hours returned AND reservation released;
 *     cancel 30 min before -> IllegalTransitionException, nothing returned or released (S9)
 *
 * Before writing test 3, predict what a wrong implementation would do. Name your tests
 * so that a failing name tells the reader which rule is broken.
 */
class Part5MineTest {
    final TestWorld w = new TestWorld();
    final FakeScheduler scheduler = new FakeScheduler();
    final FakeMailer mailer = new FakeMailer();
    final BookingService service = new BookingService(scheduler, mailer);

    // TODO: your tests here.
}
