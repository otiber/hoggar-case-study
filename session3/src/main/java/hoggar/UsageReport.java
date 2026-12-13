package hoggar;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static hoggar.BookingStatus.*;

/**
 * CR-1: computes the weekly usage per project. It does not format (CsvUsageFormat does) and
 * it does not book (BookingService does): three reasons to change, three classes.
 */
public class UsageReport {
    /** The statuses whose GPU-hours stay charged: a no-show is charged too (S11). */
    private static final Set<BookingStatus> CHARGED = EnumSet.of(CONFIRMED, IN_PROGRESS, COMPLETED, NO_SHOW);

    public List<UsageRow> weekly(Cluster cluster, LocalDate weekStart) {
        if (!Student.weekStart(weekStart).equals(weekStart)) {
            throw new IllegalArgumentException("a report week starts on a Sunday");
        }
        LocalDateTime from = weekStart.atStartOfDay();
        LocalDateTime to = from.plusDays(7);
        Map<Project, List<Booking>> byProject = cluster.bookings().stream()
                .filter(b -> !b.period().start().isBefore(from) && b.period().start().isBefore(to))
                .filter(b -> CHARGED.contains(b.status()))
                .collect(Collectors.groupingBy(Booking::project));
        return byProject.entrySet().stream()
                .map(e -> row(e.getKey(), e.getValue()))
                .sorted(Comparator.comparing(UsageRow::project))
                .toList();
    }

    private static UsageRow row(Project project, List<Booking> bookings) {
        int booked = bookings.stream().mapToInt(Booking::gpuHours).sum();
        double used = bookings.stream().filter(b -> b.status() == COMPLETED)
                .mapToDouble(b -> b.usedGpuHours().orElse(0.0)).sum();
        int noShows = (int) bookings.stream().filter(b -> b.status() == NO_SHOW).count();
        return new UsageRow(project.title(), booked, used, noShows);
    }
}
