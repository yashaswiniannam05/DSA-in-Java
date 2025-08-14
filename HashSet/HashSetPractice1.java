package HashSet;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetPractice1 {
    public static void main(String[] args) {
        // Creating HashSet
        HashSet<Integer> set = new HashSet<>();

        // Adding Elements into HashSet
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1); // This will not be added as it will be taken as duplicate value

        // Printing size of HashSet
        System.out.println("The size of set is: " + set.size());

        // Printing all elements of Hashset
        System.out.println(set);

        // Checking whether an element is present in HashSet or not
        if (set.contains(1)) {
            System.out.println("1 is present");
        }
        if (!set.contains(5)) {
            System.out.println("5 is not present in set");
        }

        // Listing all elements in the HashSet
        Iterator it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // Deleting an element from HashSet
        set.remove(1);
        if (!set.contains(1)) {
            System.out.println("1 is deleted");
        }
    }
}
