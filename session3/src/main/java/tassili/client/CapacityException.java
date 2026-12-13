package tassili.client;

/** THIRD-PARTY LIBRARY (simulated). A checked exception: the machine has not enough free resources. */
public class CapacityException extends Exception {
    private static final long serialVersionUID = 1L;

    public CapacityException(String message) { super(message); }
}
