package edgar.ghahramanyan.pluralsight.Module2.Clip1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class MemoryChurnController {

    /**
     * This endpoint intentionally generates short-lived objects to trigger
     * garbage collection pauses for the Module 1 GC Logs demo.
     */
    @GetMapping("/churn")
    public String triggerMemoryChurn() {
        System.out.println("Building massive pointer graph...");

        // 1. Build a massive web of tiny, scattered objects.
        // A HashMap of UUIDs creates millions of individual Map Nodes, Strings, and char arrays.
        // Tracing these pointers is the most expensive thing a Garbage Collector can do.
        Map<String, String> liveData = new HashMap<>();

        for (int i = 0; i < 2_500_000; i++) {
            liveData.put(UUID.randomUUID().toString(), UUID.randomUUID().toString());
        }

        // 2. Abandon the massive data structure so it becomes garbage
        liveData = null;

        System.out.println("Data abandoned. Forcing single-threaded GC sweep...");

        // 3. Force a Full GC.
        // Because we limited the JVM to 1 thread (-XX:ParallelGCThreads=1) and gave it 1GB to scan,
        // this will take a massive amount of time to sweep.
        System.gc();

        return "Churn complete: Massive single-threaded pointer trace forced.";
    }
}