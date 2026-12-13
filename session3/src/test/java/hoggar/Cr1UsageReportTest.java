package hoggar;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static hoggar.TestWorld.*;
import static org.junit.jupiter.api.Assertions.*;

/** CR-1: the weekly usage report. Reference tests (students write their own). */
class Cr1UsageReportTest {
    final TestWorld w = new TestWorld();
    final Node node4 = new Node("node4");
    final Cluster cluster = new Cluster(List.of(w.node, node4));
    final Project thesis = new Project("Arabic LLM", ProjectKind.DOCTORAL, w.teacher, List.of(w.yacine));
    static final LocalDate SUNDAY = LocalDate.of(2026, 12, 6);

    private Booking confirmed(Node n, User u, Project p, int gpus, Period period) {
        Booking b = n.hold(u, p, gpus, period).orElseThrow();
        b.confirm("slurm-x");
        return b;
    }

    @Test
    void oneRowPerProjectSortedByTitleWithBookedUsedAndNoShows() {
        confirmed(w.node, w.amina, w.project, 2, period(4));                       // 8, still confirmed
        Booking done = confirmed(node4, w.yacine, thesis, 1, period(3));
        done.start();
        done.complete(2.5);                                                          // 3 booked, 2.5 used
        Booking missed = confirmed(node4, w.yacine, thesis, 1, period(2, MONDAY_10H.plusDays(1)));
        missed.start();
        missed.markNoShow();                                                         // 2 booked, counted

        List<UsageRow> rows = new UsageReport().weekly(cluster, SUNDAY);
        assertEquals(List.of(new UsageRow("Arabic ASR", 8, 0.0, 0),
                             new UsageRow("Arabic LLM", 5, 2.5, 1)), rows);
    }

    @Test
    void refusedCancelledAndPendingBookingsAreNotCharged() {
        w.node.hold(w.amina, w.project, 1, period(1)).orElseThrow().reject();
        Booking pending = w.node.hold(w.amina, w.project, 1, period(1, MONDAY_10H.plusHours(2))).orElseThrow();
        pending.awaitApproval();
        assertTrue(new UsageReport().weekly(cluster, SUNDAY).isEmpty());
    }

    @Test
    void onlyBookingsStartingInTheWeekCount() {
        confirmed(w.node, w.amina, w.project, 1, period(1, MONDAY_10H.minusDays(2)));   // Saturday before
        confirmed(w.node, w.amina, w.project, 1, period(1, MONDAY_10H.plusDays(6)));    // next Sunday
        confirmed(w.node, w.amina, w.project, 1, period(1, MONDAY_10H.plusDays(5)));    // Saturday: in
        assertEquals(1, new UsageReport().weekly(cluster, SUNDAY).get(0).bookedGpuHours());
    }

    @Test
    void aReportWeekStartsOnSunday() {
        assertThrows(IllegalArgumentException.class, () -> new UsageReport().weekly(cluster, SUNDAY.plusDays(1)));
    }

    @Test
    void csvHasAHeaderAndOneLinePerRow() {
        String csv = new CsvUsageFormat().format(List.of(new UsageRow("Arabic LLM", 5, 2.5, 1)));
        assertEquals("project;booked_gpu_hours;used_gpu_hours;no_shows\nArabic LLM;5;2.5;1\n", csv);
    }

    @Test
    void aTitleContainingTheSeparatorIsQuoted() {
        String csv = new CsvUsageFormat().format(List.of(new UsageRow("Vision; \"edge\" models", 1, 0, 0)));
        assertTrue(csv.endsWith("\"Vision; \"\"edge\"\" models\";1;0.0;0\n"));
    }
}
