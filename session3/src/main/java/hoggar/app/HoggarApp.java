package hoggar.app;

import hoggar.*;
import hoggar.infra.HttpAuditLog;
import hoggar.infra.SlurmScheduler;
import hoggar.infra.SmtpMailer;

import java.io.PrintStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The composition root (CR-4): the only place that knows the concrete classes. Everything
 * else depends on interfaces and receives its collaborators.
 */
public final class HoggarApp {
    private HoggarApp() { }

    public static void main(String[] args) {
        run(System.out);
    }

    static void run(PrintStream out) {
        QuotaTable limits = QuotaTable.defaults();
        List<Node> nodes = new ArrayList<>();
        for (int i = 1; i <= 6; i++) nodes.add(new Node("node" + i));      // S1: six nodes of 4 GPUs
        Cluster hoggar = new Cluster(nodes);

        BookingService service = new BookingService(
                new SlurmScheduler("hoggar-head", out),
                new SmtpMailer(out),
                new HttpAuditLog("https://audit.example/api/entries", out));
        BookingQueries queries = new ClusterQueries(hoggar);

        // A short demonstration instead of a web interface.
        Teacher amrani = new Teacher("t1", "Dr. Amrani", "AI");
        Student amina = new Student("s1", "Amina", limits);
        Project asr = new Project("Arabic ASR", ProjectKind.FINAL_YEAR, amrani, List.of(amina));
        LocalDateTime start = LocalDateTime.of(2026, 12, 7, 10, 0);
        BookingResult r = service.book(amina, asr, hoggar.node("node3").orElseThrow(), 2,
                new Period(start, start.plusHours(4)));
        out.println("outcome: " + r.outcome());
        out.println("remaining: " + queries.remainingQuota(amina, asr, start.toLocalDate()).orElseThrow());
        out.print(new CsvUsageFormat().format(new UsageReport().weekly(hoggar, Student.weekStart(start.toLocalDate()))));
    }
}
