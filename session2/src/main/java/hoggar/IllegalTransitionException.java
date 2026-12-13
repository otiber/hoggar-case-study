package hoggar;

/** An event that the state machine does not allow in the current state. */
public class IllegalTransitionException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public IllegalTransitionException(String message) { super(message); }
}
