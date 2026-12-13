package hoggar;

import org.junit.jupiter.api.Test;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * CR-1: the weekly usage report (SRP). Your tests.
 *
 * Acceptance criteria:
 *   One row per project that has at least one charged booking starting in the week
 *   (Sunday 00:00 to the next Sunday 00:00), rows sorted by project title.
 *   booked = GPU-hours of the bookings Confirmed, In progress, Completed or No-show;
 *   used = GPU-hours recorded at completion; no-shows = number of No-show bookings.
 *   Requested, Pending approval, Refused, Expired and Cancelled bookings are not counted.
 *   CSV: header project;booked_gpu_hours;used_gpu_hours;no_shows, then one line per row;
 *   used with one decimal (2.5); a title containing ; or a double quote is quoted.
 *   A week that does not start on a Sunday is rejected.
 *
 * One test per criterion at least. Name each test after the rule it checks.
 */
class Cr1UsageReportTest {

    // TODO
}
