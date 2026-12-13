package tassili.client;

import java.time.Instant;

/** THIRD-PARTY LIBRARY (simulated). The answer to a successful submit. */
public record ReservationTicket(String ticketId, String machine, Instant notBefore, Instant leaseEnd) { }
