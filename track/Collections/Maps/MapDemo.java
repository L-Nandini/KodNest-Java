package track.Collections.Maps;

import java.util.*;

class StudentMap {
    int roll;
    String name;
    double marks;

    StudentMap(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}

public class MapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> h = new HashMap<>();
        h.put(1, "ANU");
        h.put(2, "Raju");
        h.put(3, "Manu");
        h.put(4, "Vijay");
        h.put(4, "Rani");
        System.out.println(h);
        StudentMap s1 = new StudentMap(11, "Amith", 87.5);
        StudentMap s2 = new StudentMap(12, "sumith", 68.5);
        StudentMap s3 = new StudentMap(13, "Roith", 78.5);
        HashMap hm = new HashMap();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(1, s3);
        System.out.println(hm);
        System.out.println("Keys..........");
        Set res = hm.keySet();
        Iterator itr = res.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        System.out.println("Values..........");
        Collection res1 = hm.values();
        Iterator itr1 = res1.iterator();
        while (itr1.hasNext()) {
            System.out.println(itr1.next());
        }
        System.out.println("Using Entry Set..........");
        Set res3 = hm.entrySet();
        Iterator itr3 = res3.iterator();
        while (itr3.hasNext()) {
            System.out.println(itr3.next());
        }

        System.out.println(hm.get(1));
        System.out.println(hm.get(10));
        System.out.println(hm.containsKey(1));
        System.out.println(hm.containsKey(10));

    }
}
