package hoggar;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

/** The nodes of one installation. Gives the report and the queries one place to read bookings. */
public class Cluster {
    private final List<Node> nodes;

    public Cluster(Collection<Node> nodes) {
        if (nodes.isEmpty()) throw new IllegalArgumentException("a cluster has at least one node");
        if (new HashSet<>(nodes.stream().map(Node::name).toList()).size() != nodes.size()) {
            throw new IllegalArgumentException("node names must be unique");
        }
        this.nodes = List.copyOf(nodes);
    }

    public List<Node> nodes() { return nodes; }

    public Optional<Node> node(String name) {
        return nodes.stream().filter(n -> n.name().equals(name)).findFirst();
    }

    public List<Booking> bookings() {
        return nodes.stream().flatMap(n -> n.bookings().stream()).toList();
    }

    public List<Booking> bookingsOf(User user) {
        return bookings().stream().filter(b -> b.user() == user).toList();
    }
}
