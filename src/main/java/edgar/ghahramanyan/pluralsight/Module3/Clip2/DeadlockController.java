package edgar.ghahramanyan.pluralsight.Module3.Clip2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeadlockController {

    // The two resources our threads will fight over
    private final Object databaseLockA = new Object();
    private final Object databaseLockB = new Object();

    @GetMapping("/deadlock")
    public String triggerDeadlock() {
        System.out.println("Initiating deadlock sequence...");

        Thread thread1 = new Thread(() -> {
            synchronized (databaseLockA) {
                System.out.println("Thread-1: Acquired Lock A. Waiting for Lock B...");
                // Sleep to guarantee Thread 2 has time to grab Lock B
                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (databaseLockB) {
                    System.out.println("Thread-1: Acquired Lock B.");
                }
            }
        }, "Deadlocked-Worker-1");

        Thread thread2 = new Thread(() -> {
            synchronized (databaseLockB) {
                System.out.println("Thread-2: Acquired Lock B. Waiting for Lock A...");
                // Sleep to guarantee Thread 1 has time to grab Lock A
                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (databaseLockA) {
                    System.out.println("Thread-2: Acquired Lock A.");
                }
            }
        }, "Deadlocked-Worker-2");

        thread1.start();
        thread2.start();

        return "Deadlock triggered! Go to IntelliJ to capture the Thread Dump.";
    }
}