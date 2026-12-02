package track.Collections.IterationsInCollections;

import java.util.*;

public class CollectionsMethods {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(100);
        al.add(50);
        al.add(150);
        al.add(25);
        al.add(125);
        al.add(75);
        al.add(175);
        al.add(150);

        System.out.println("Before sorting.....");
        System.out.println(al);

        Collections.sort(al);

        System.out.println("After sorting.....");
        System.out.println(al);

        System.out.println(Collections.min(al));
        System.out.println(Collections.max(al));

        ArrayList al2 = new ArrayList<>();
        al2.add("Zooni");
        al2.add("Anu");
        al2.add("Banu");
        al2.add("Raia");
        al2.add("soni");
        al2.add("Yuva");

        System.out.println("Before sorting.....");
        System.out.println(al2);
        // first priority capital letter then small letters
        Collections.sort(al2);

        System.out.println("After sorting.....");
        System.out.println(al2);

    }
}
