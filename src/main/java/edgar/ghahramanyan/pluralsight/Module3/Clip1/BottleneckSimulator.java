package edgar.ghahramanyan.pluralsight.Module3.Clip1;

public class BottleneckSimulator {
    // A synchronized method that holds the lock indefinitely
    public static synchronized void simulateWork() {
        try {
            // Keep the thread active and holding the lock for a very long time
            Thread.sleep(9999999); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        System.out.println("Starting Bottleneck Simulator...");
        
        // Spin up 50 threads that all try to access the synchronized method at the same time
        for (int i = 1; i <= 50; i++) {
            Thread t = new Thread(BottleneckSimulator::simulateWork, "Worker-Thread-" + i);
            t.start();
        }

        System.out.println("50 Worker Threads launched. The application is now frozen.");
    }
}
