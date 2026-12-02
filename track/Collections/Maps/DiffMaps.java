package track.Collections.Maps;

import java.util.*;

public class DiffMaps {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(30, "Ravi");
        hm.put(10, "Kiran");
        hm.put(20, "Anu");
        System.out.println(hm);
        LinkedHashMap<Integer, String> lhm = new LinkedHashMap<>();
        lhm.put(30, "Ravi");
        lhm.put(10, "Kiran");
        lhm.put(20, "Anu");
        System.out.println(lhm);
        TreeMap<Integer, String> tm = new TreeMap<>();
        tm.put(30, "Ravi");
        tm.put(10, "Kiran");
        tm.put(20, "Anu");
        System.out.println(tm);

        System.out.println("Using entry set and enhanced for loop");
        for (Map.Entry<Integer, String> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
