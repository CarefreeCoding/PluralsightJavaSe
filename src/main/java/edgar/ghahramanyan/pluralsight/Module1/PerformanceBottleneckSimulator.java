package edgar.ghahramanyan.pluralsight.Module1;
import java.util.ArrayList;
import java.util.List;

/**
 * A sample application designed to intentionally cause CPU hotspots,
 * memory pressure (GC spikes), and severe thread lock contention.
 * Used for demonstrating JFR and JMC profiling.
 */
public class PerformanceBottleneckSimulator {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("Starting Performance Bottleneck Simulator...");
        System.out.println("Target PID for jcmd: " + ProcessHandle.current().pid());
        System.out.println("Generating CPU load, GC pressure, and Lock Contention...");
        System.out.println("==================================================");

        SharedResource resource = new SharedResource();

        // Spawn 10 worker threads that will constantly fight for the same lock
        for (int i = 0; i < 10; i++) {
            Thread worker = new Thread(new Worker(resource), "Business-Worker-Thread-" + i);
            worker.start();
        }
    }
}

/**
 * This class represents the flawed business logic you will refactor in Step 4.
 */
class SharedResource {
    private long sharedCounter = 0;

    // ADDED: A list to temporarily hold large objects, forcing the GC to work harder
    private List<byte[]> garbageList = new ArrayList<>();

    // =====================================================================
    // DEMO STEP 4 TARGET:
    // This is the method you will show in your IDE.
    // The flaw is that the ENTIRE method is synchronized, even the parts
    // that don't need to be. This forces threads to wait in line (Blocked)
    // while the current thread does expensive, non-critical math.
    // =====================================================================
    public synchronized void processBusinessLogic() {

        // --- NON-CRITICAL SECTION ---
        // Generates massive CPU load (Hot Methods) and Garbage (GC Spikes)
        generateCpuAndMemoryLoad();

        // --- CRITICAL SECTION ---
        // This is the only part that actually modifies shared state!
        sharedCounter++;
    }

    /**
     * Simulates heavy business logic.
     * In JMC's "Method Profiling" view, this will show up as your #1 Hot Method.
     */
    private void generateCpuAndMemoryLoad() {
        // 1. Generate Garbage to create GC Pauses (For Clip 2 Demo)
        // Allocate 2MB chunks and hold them to force a measurable >0ms GC pause
        garbageList.add(new byte[2 * 1024 * 1024]);
        if (garbageList.size() > 500) {
            // INCREASED to 500 (~1GB) to force a massive, visible drop on the memory graph
            garbageList.clear();
        }

        // 2. Burn CPU cycles so it appears as a Hot Method (For Clip 3 Demo)
        double result = 0;
        for (int i = 0; i < 15000; i++) {
            result += Math.tan(Math.random()) * Math.atan(Math.random());
        }
    }
}

/**
 * A simple worker that runs endlessly, trying to execute the business logic.
 */
class Worker implements Runnable {
    private final SharedResource resource;

    public Worker(SharedResource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        // Run non-stop so you have time to start/stop the JFR recording
        while (true) {
            resource.processBusinessLogic();
        }
    }
}
