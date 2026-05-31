
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class ParallelTask implements Callable<String> {
    private final int taskId;

    public ParallelTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public String call() throws Exception {
        Thread.sleep(200); // Simulate processing latency
        return "Task Processing Result Status from Worker ID #" + taskId;
    }
}

public class ExecutorServiceDemo {
    public static void main(String[] args) {
        // Instantiate fixed thread pooling worker orchestration channels
        ExecutorService poolManager = Executors.newFixedThreadPool(3);
        List<Future<String>> futuresTrackList = new ArrayList<>();

        try {
            for (int i = 1; i <= 5; i++) {
                ParallelTask task = new ParallelTask(i);
                Future<String> trackingPromise = poolManager.submit(task);
                futuresTrackList.add(trackingPromise);
            }

            System.out.println("Gathering computed parallel metrics records:");
            for (Future<String> completeFuture : futuresTrackList) {
                // Future.get() blocks until the specific task completes execution
                System.out.println("Fetched Data Stream Response: " + completeFuture.get());
            }
        } catch (Exception e) {
            System.err.println("Runtime tracking exception identified: " + e.getMessage());
        } finally {
            // Shut down the pool manager to release system resources
            poolManager.shutdown();
            System.out.println("Executor Service pool terminated successfully.");
        }
    }
}