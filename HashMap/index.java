import java.util.HashMap;

public class index {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        // Adding elements in hashmap 0(1)
        map.put("BCA", 100);
        map.put("MCA", 200);
        map.put("BTECH", 300);
        map.put("BCOM", 400);

        // Getting an element 0(1)
        int x = map.get("BCOM");
        System.out.println("The value of BCOM is :" + x);

        // Contains - Checking a key existis or not 0(1)
        System.out.println("the value contains : " + map.containsKey("BCA"));

        // Remove a value 0(1)
        map.remove("BTECH");
        System.out.println(map);

        // Size of map
        System.out.println("The size of map is : " + map.size());

        // clear - it clear all the hashmap
        // map.clear();

    }
}