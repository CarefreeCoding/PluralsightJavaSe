package edgar.ghahramanyan.pluralsight.Module2.Clip3;

import java.util.*;

public class OutOfMemoryGenerator {
    private Map<String, Product> cache = new HashMap<>();

    public void simulateOvernightTraffic() {
        System.out.println("Simulating overnight server traffic...");
        while (true) {
            // Generating bulky dummy data to represent a database result
            String id = UUID.randomUUID().toString();
            // 10KB payload per product to quickly exhaust the 64MB heap
            cache.put(id, new Product(id, new byte[1024 * 10]));
        }
    }

    public static void main(String[] args) {
        OutOfMemoryGenerator serverCache = new OutOfMemoryGenerator();
        try {
            serverCache.simulateOvernightTraffic();
        } catch (OutOfMemoryError e) {
            System.out.println("Crash successful! Generating crash.hprof...");
            throw e;
        }
    }
}

// A bulky object so the IDE profiler flags it as the primary memory consumer
class Product {
    private String id;
    private byte[] payload;

    public Product(String id, byte[] payload) {
        this.id = id;
        this.payload = payload;
    }
}