package hoggar.infra;

import hoggar.Booking;
import hoggar.Mailer;

import java.io.PrintStream;

/** Stand-in for the school's mail server: prints the messages it would send. */
public class SmtpMailer implements Mailer {
    private final PrintStream out;

    public SmtpMailer(PrintStream out) { this.out = out; }

    @Override
    public void sendConfirmation(Booking b) { send(b.user().name(), "Booking confirmed on " + b.node().name()); }

    @Override
    public void sendRefusal(Booking b) { send(b.user().name(), "Booking refused by the scheduler"); }

    @Override
    public void notifySupervisor(Booking b) {
        send(b.project().supervisor().name(), "Approval needed for " + b.user().name());
    }

    private void send(String to, String text) { out.printf("[mail] to %s: %s%n", to, text); }
}
