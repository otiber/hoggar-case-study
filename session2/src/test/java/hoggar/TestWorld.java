package hoggar;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Test doubles and a small world to start each test from. */
class TestWorld {
    /** The quota week started on Sunday 6 December 2026. */
    static final LocalDateTime MONDAY_10H = LocalDateTime.of(2026, 12, 7, 10, 0);
    static final LocalDate MONDAY = MONDAY_10H.toLocalDate();

    static Period period(int hours) { return period(hours, MONDAY_10H); }

    static Period period(int hours, LocalDateTime start) {
        return new Period(start, start.plusHours(hours));
    }

    final Teacher teacher = new Teacher("t1", "Dr. Amrani", "AI");
    final Student amina = new Student("s1", "Amina");
    final Student yacine = new Student("s2", "Yacine");
    final Student outsider = new Student("s3", "Lina");
    final Project project = new Project("Arabic ASR", ProjectKind.FINAL_YEAR, teacher, List.of(amina, yacine));
    final Node node = new Node("node3");

    /** Plays Slurm. It can be told to refuse. */
    static class FakeScheduler implements Scheduler {
        boolean refuse;
        final List<String> reserved = new ArrayList<>();
        final List<String> released = new ArrayList<>();

        FakeScheduler() { this(false); }
        FakeScheduler(boolean refuse) { this.refuse = refuse; }

        @Override
        public Optional<String> reserve(String nodeName, int gpus, Period period) {
            reserved.add(nodeName + ":" + gpus);
            return refuse ? Optional.empty() : Optional.of("slurm-" + reserved.size());
        }

        @Override
        public void release(String reservationId) { released.add(reservationId); }
    }

    /** Records the messages instead of sending them. */
    static class FakeMailer implements Mailer {
        final List<String> sent = new ArrayList<>();

        @Override public void sendConfirmation(Booking b) { sent.add("confirmation"); }
        @Override public void sendRefusal(Booking b) { sent.add("refusal"); }
        @Override public void notifySupervisor(Booking b) { sent.add("supervisor"); }
    }
}
