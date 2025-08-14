package HashMap;

import java.util.*;

public class HashMapPractice1 {
    public static void main(String[] args) {
        // Creating HashMap
        HashMap<String, Integer> map = new HashMap<>();

        // Adding Elements in HashMap
        map.put("India", 120);
        map.put("China", 150);
        map.put("US", 30);

        // Printing all elements of HashMap
        System.out.println(map);

        // Printing size of HashMap
        System.out.println(map.size());

        // Updating an Element in HashMap
        System.out.println("After Updating");
        map.put("China", 180);

        // Checking whether an element is present in the HashMap or not
        if (map.containsKey("India")) {
            System.out.println("India is present");
        } else {
            System.out.println("India is not present");
        }

        // To get value of a particular key
        System.out.println(map.get("China"));

        // Iterating in HashMap using entrySet
        System.out.println("Iterating in HashMap using entrySet");
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        // Iterating in HashMap using keySet
        System.out.println("Iterating in HashMap using keySet");
        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key + " : " + map.get(key));
        }

        // To remove a pair
        map.remove("China");
        System.out.println(map);
    }
}
