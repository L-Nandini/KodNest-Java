package track.Collections.IterationsInCollections;

import java.util.*;

public class ListIteratorDemo {
    public static void main(String args[]) {
        ArrayList al = new ArrayList();
        al.add(100);
        al.add(50);
        al.add(150);
        al.add(25);
        al.add(125);
        al.add(75);
        al.add(175);
        al.add(150);

        // first we need to traverse forward then only we can able to traverse back
        // otherwise previous will give false
        ListIterator it = al.listIterator();
        System.out.println(it.hasPrevious());
        System.out.println("Using Iterator");

        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }

        System.out.println();
        System.out.println("Using Iterator remove");
        while (it.hasPrevious()) {
            System.out.print(it.previous() + " ");
        }
    }
}
