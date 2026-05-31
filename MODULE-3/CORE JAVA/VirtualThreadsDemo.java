
import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

public class VirtualThreadsDemo {
    public static void main(String[] args) throws InterruptedException {
        int totalThreadsCount = 100_000;
        AtomicInteger activeCounter = new AtomicInteger(0);

        Instant trackStart = Instant.now();

        Thread.Builder.OfVirtual vThreadBuilder = Thread.ofVirtual().name("vthread-", 0);
        Thread[] threadsArray = new Thread[totalThreadsCount];

        for (int i = 0; i < totalThreadsCount; i++) {
            threadsArray[i] = vThreadBuilder.start(() -> {
                activeCounter.incrementAndGet();
                try {
                    Thread.sleep(Duration.ofMillis(10)); // Tiny simulated operations payload delay
                } catch (InterruptedException ignored) {}
            });
        }

        // Wait until all parallel structures complete tracking activities
        for (int i = 0; i < totalThreadsCount; i++) {
            threadsArray[i].join();
        }

        Instant trackEnd = Instant.now();
        long executionDuration = Duration.between(trackStart, trackEnd).toMillis();

        System.out.println("Finished handling scaling metrics validation test.");
        System.out.println("Successfully processed total tasks quantity: " + activeCounter.get());
        System.out.println("Execution duration for 100,000 threads: " + executionDuration + " ms");
        System.out.println("\nPerformance Note: Traditional platforms capping system threads would likely crash with an OOM (OutOfMemoryError) or run significantly slower due to OS thread overhead.");
    }
}