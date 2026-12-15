package InitializerBlocks;

import java.util.HashMap;
import java.util.Map;

public class HttpStatusRegistry {
    public static final Map<Integer, String> MESSAGES = new HashMap<>();

    // Static initializer block
    static {
        MESSAGES.put(200, "OK");
        MESSAGES.put(404, "Not Found");
        MESSAGES.put(500, "Internal Server Error");
        System.out.println("Static block: HTTP status map initialized");
    }

    public static void main(String[] args) {
        System.out.println("200 -> " + HttpStatusRegistry.MESSAGES.get(200));
        System.out.println("404 -> " + HttpStatusRegistry.MESSAGES.get(404));
    }
}
