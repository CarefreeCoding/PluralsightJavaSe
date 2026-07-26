package edgar.ghahramanyan.pluralsight.Module2.Clip2;

import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;

public class MemoryLeakSimulator {

    public static void main(String[] args) throws InterruptedException {
        // Automatically discover the PID so you don't have to run 'jcmd' blindly
        String pid = ManagementFactory.getRuntimeMXBean().getName().split("@")[0];

        System.out.println("==================================================");
        System.out.println("Memory Leak Simulator started on PID: " + pid);
        System.out.println("==================================================");
        System.out.println("Run this command in a separate terminal to capture the dump:");
        System.out.println("jcmd " + pid + " GC.heap_dump /tmp/dump.hprof");
        System.out.println("==================================================\n");

        SharedResource resource = new SharedResource();

        // Loop indefinitely to build up a massive retained heap size
        while (true) {
            resource.cacheUserSession();

            // Print the current estimated heap usage so you know when to trigger the dump
            long usedMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
            System.out.println("Current Retained Heap: " + (usedMem / 1024 / 1024) + " MB");

            // Sleep for 100ms. This leaks 10MB per second, giving you plenty of time
            // to open a second terminal and capture the dump before it crashes with an OOME.
            Thread.sleep(100);
        }
    }
}

class SharedResource {

    /**
     * This is the exact line of code your script highlights at the end of the demo.
     * Because it is a class-level variable on an active object, the JVM considers
     * it a GC Root, meaning this memory can never be garbage collected.
     */
    private List<byte[]> garbageList = new ArrayList<>();

    public void cacheUserSession() {
        // Allocate a 1 Megabyte array representing "user session data"
        byte[] simulatedSessionData = new byte[1024 * 1024];

        // Assign a value to prevent JVM compiler optimizations from ignoring it
        simulatedSessionData[0] = 1;

        // Add it to the list without ever clearing it (The Leak)
        garbageList.add(simulatedSessionData);
    }
}