package tassili.client;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

/** THIRD-PARTY LIBRARY (simulated). What to reserve: resources on a machine, from an instant, for a lease. */
public record ReservationSpec(String machine, Map<String, Integer> resources, Instant notBefore, Duration lease) {
    public ReservationSpec {
        resources = Map.copyOf(resources);
    }
}
