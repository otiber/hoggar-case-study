package hoggar;

import java.util.List;
import java.util.Locale;

/** CR-1: one output format. A PDF format next semester is a new class, not an edit here. */
public class CsvUsageFormat {
    static final String HEADER = "project;booked_gpu_hours;used_gpu_hours;no_shows";

    public String format(List<UsageRow> rows) {
        StringBuilder out = new StringBuilder(HEADER).append('\n');
        for (UsageRow r : rows) {
            out.append(quote(r.project())).append(';')
               .append(r.bookedGpuHours()).append(';')
               .append(String.format(Locale.ROOT, "%.1f", r.usedGpuHours())).append(';')
               .append(r.noShows()).append('\n');
        }
        return out.toString();
    }

    /** A title may contain the separator: quote it, doubling any quote inside (RFC 4180 style). */
    private static String quote(String field) {
        if (field.contains(";") || field.contains("\"") || field.contains("\n")) {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }
}
