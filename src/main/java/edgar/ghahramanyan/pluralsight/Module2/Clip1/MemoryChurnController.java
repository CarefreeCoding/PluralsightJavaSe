package edgar.ghahramanyan.pluralsight.Module2.Clip1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MemoryChurnController {

    /**
     * This endpoint intentionally generates short-lived objects to trigger
     * garbage collection pauses for the Module 1 GC Logs demo.
     */
    @GetMapping("/churn")
    public String triggerMemoryChurn() {

        int iterations = 200; // 200 iterations * 1MB = 200MB of garbage per request

        for (int i = 0; i < iterations; i++) {
            // Allocate a 1 Megabyte array
            byte[] temporaryGarbage = new byte[1024 * 1024];

            // Assign a value to prevent the JVM's Dead Code Elimination (DCE)
            // compiler optimization from ignoring this allocation entirely.
            temporaryGarbage[0] = 1;
            temporaryGarbage[temporaryGarbage.length - 1] = 1;
        }

        return "Churn complete: 200MB of temporary objects created and abandoned.";
    }
}