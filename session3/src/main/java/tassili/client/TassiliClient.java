package tassili.client;

/**
 * THIRD-PARTY LIBRARY (simulated): the client of the Tassili cluster, run by Kubernetes.
 * You cannot modify this package: it comes from the vendor as a JAR.
 */
public interface TassiliClient {
    /** The resource name of a GPU in a ReservationSpec. */
    String GPU = "nvidia.com/gpu";

    /** Reserves the resources, or throws CapacityException if the machine is full. */
    ReservationTicket submit(ReservationSpec spec) throws CapacityException;

    /** Gives the resources back. An unknown ticket is an IllegalArgumentException. */
    void withdraw(String ticketId);
}
