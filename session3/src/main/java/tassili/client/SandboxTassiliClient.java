package tassili.client;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * THIRD-PARTY LIBRARY (simulated): the vendor's in-memory sandbox, for tests and demos.
 * It is deliberately simple: it refuses a request when the GPUs of all overlapping tickets
 * plus the new ones exceed the machine's capacity.
 */
public class SandboxTassiliClient implements TassiliClient {
    private final Map<String, Integer> capacity;
    private final Map<String, ReservationTicket> tickets = new LinkedHashMap<>();
    private final Map<String, Integer> gpusOf = new HashMap<>();
    private int next = 1;

    /** @param machines machine name -> number of GPUs, e.g. {"tassili-a": 8} */
    public SandboxTassiliClient(Map<String, Integer> machines) {
        this.capacity = Map.copyOf(machines);
    }

    @Override
    public synchronized ReservationTicket submit(ReservationSpec spec) throws CapacityException {
        Integer cap = capacity.get(spec.machine());
        if (cap == null) throw new IllegalArgumentException("unknown machine " + spec.machine());
        int gpus = spec.resources().getOrDefault(GPU, 0);
        if (gpus < 1) throw new IllegalArgumentException("no " + GPU + " requested");
        Instant from = spec.notBefore();
        Instant to = from.plus(spec.lease());
        int used = tickets.values().stream()
                .filter(t -> t.machine().equals(spec.machine()))
                .filter(t -> t.notBefore().isBefore(to) && from.isBefore(t.leaseEnd()))
                .mapToInt(t -> gpusOf.get(t.ticketId())).sum();
        if (used + gpus > cap) throw new CapacityException(spec.machine() + ": " + (cap - used) + " GPUs free");
        ReservationTicket ticket = new ReservationTicket("tsl-" + next++, spec.machine(), from, to);
        tickets.put(ticket.ticketId(), ticket);
        gpusOf.put(ticket.ticketId(), gpus);
        return ticket;
    }

    @Override
    public synchronized void withdraw(String ticketId) {
        if (tickets.remove(ticketId) == null) throw new IllegalArgumentException("unknown ticket " + ticketId);
        gpusOf.remove(ticketId);
    }

    /** For inspection in tests and demos. */
    public synchronized List<ReservationTicket> tickets() { return new ArrayList<>(tickets.values()); }
}
