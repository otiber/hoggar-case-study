package hoggar;

public interface Mailer {
    void sendConfirmation(Booking booking);

    void sendRefusal(Booking booking);

    void notifySupervisor(Booking booking);
}
