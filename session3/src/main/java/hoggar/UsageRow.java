package hoggar;

/** One line of the weekly usage report (CR-1). */
public record UsageRow(String project, int bookedGpuHours, double usedGpuHours, int noShows) { }
