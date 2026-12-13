package hoggar;

import org.junit.jupiter.api.RepeatedTest;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.*;

import static hoggar.TestWorld.period;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Optional (P-1): the race of S2 with real threads.
 * Remove "synchronized" from Node and run it several times: most rounds fail, and the
 * number changes from run to run and from machine to machine.
 * A failing run proves a bug; a passing run does not prove its absence.
 */
class OptionalThreadsTest {

    @RepeatedTest(200)
    void twoThreadsNeverGetTheSameLastGpus() throws Exception {
        TestWorld w = new TestWorld();
        w.node.hold(w.amina, w.project, 2, period(4));               // 2 GPUs left
        CyclicBarrier barrier = new CyclicBarrier(2);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Callable<Optional<Booking>> request = () -> {
                barrier.await();                                     // start together
                return w.node.hold(w.yacine, w.project, 2, period(4));
            };
            List<Future<Optional<Booking>>> results = pool.invokeAll(List.of(request, request));
            long granted = 0;
            for (Future<Optional<Booking>> f : results) {
                if (f.get().isPresent()) granted++;
            }
            assertEquals(1, granted);
        } finally {
            pool.shutdown();
        }
    }
}
