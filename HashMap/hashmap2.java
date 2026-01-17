import java.util.HashMap;
import java.util.Set;

public class hashmap2 {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Abhishek", 100);
        map.put("Pawan", 52);
        map.put("Niyam", 200);
        map.put("Anant", 300);

        // Iterate on map
        Set<String> keys = map.keySet();
        for (String k : keys) {
            System.out.println("key = " + k + ", value = " + map.get(k));
        }
    }
}
