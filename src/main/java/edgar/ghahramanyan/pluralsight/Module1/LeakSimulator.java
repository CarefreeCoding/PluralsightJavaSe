package edgar.ghahramanyan.pluralsight.Module1;

import java.util.HashMap;
import java.util.Map;

public class LeakSimulator {
    public static void main(String[] args) {
        Map<Integer, String> cache = new HashMap<>();
        int i = 0;
        // This infinite loop will fill the heap and cause an OutOfMemoryError
        while (true) {
            cache.put(i++, "This string takes up memory space over and over again " + i);
        }
    }
}