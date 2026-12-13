package hoggar;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ClusterQueries implements BookingQueries {
    private final Cluster cluster;

    public ClusterQueries(Cluster cluster) { this.cluster = cluster; }

    @Override
    public List<BookingView> bookingsOf(User user) {
        return cluster.bookingsOf(user).stream()
                .sorted(Comparator.comparing((Booking b) -> b.period().start()))
                .map(BookingView::of)
                .toList();
    }

    @Override
    public Optional<Integer> remainingQuota(User user, Project project, LocalDate day) {
        if (!project.isMember(user)) throw new IllegalArgumentException("not a member of the project");
        return user.quotaFor(day, project.kind()).map(Quota::remaining);
    }
}
