package hoggar.app;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** CR-4: the composition root wires everything; a smoke test runs it once. */
class HoggarAppTest {

    @Test
    void theApplicationStartsBooksAndReports() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        HoggarApp.run(new PrintStream(bytes, true, StandardCharsets.UTF_8));
        String out = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(out.contains("outcome: CONFIRMED"), out);
        assertTrue(out.contains("remaining: 12"), out);
        assertTrue(out.contains("Arabic ASR;8;0.0;0"), out);
        assertTrue(out.contains("[audit POST"), out);
    }
}
