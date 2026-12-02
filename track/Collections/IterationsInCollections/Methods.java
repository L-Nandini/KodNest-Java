package track.Collections.IterationsInCollections;

import java.util.*;

public class Methods {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        int ind = Collections.binarySearch(al, 30);
        System.out.println("index 30: " + ind);
        System.out.println("index 50: " + Collections.binarySearch(al, 50));

        Collections.shuffle(al);
        System.out.println("After Shuffle: " + al);

        Collections.sort(al);
        System.out.println("After sort: " + al);

        Collections.swap(al, 0, 2);
        System.out.println("After swap index0 and 2: " + al);

        ArrayList al1 = new ArrayList();
        al1.add(10);
        al1.add(20);
        al1.add(10);
        al1.add(20);
        al1.add(30);
        al1.add(40);
        al1.add(10);
        al1.add(50);
        al1.add(10);
        System.out.println("Frequency of 10: " + Collections.frequency(al1, 10));

    }
}
