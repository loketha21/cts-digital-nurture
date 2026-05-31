
class WorkerThread extends Thread {
    private String taskName;

    public WorkerThread(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(taskName + " executing iteration: " + i + " on branch " + Thread.currentThread().getName());
            try {
                Thread.sleep(500); // Simulate execution delay
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        WorkerThread thread1 = new WorkerThread("Task Alpha");
        WorkerThread thread2 = new WorkerThread("Task Beta");

        thread1.start();
        thread2.start();
    }
}