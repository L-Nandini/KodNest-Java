package track.Collections.IterationsInCollections;

import java.util.*;

public class IteratorDemo {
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

        System.out.println("Using For Loop");
        for (int i = 0; i < al.size(); i++) {
            System.out.print(al.get(i) + " ");
        }

        System.out.println();
        System.out.println("Using ADV For Loop");
        for (Object x : al) {
            System.out.print(x + " ");
        }

        System.out.println();
        System.out.println("Using Iterator");
        Iterator it = al.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }

        Iterator itr = al.iterator();
        System.out.println();
        System.out.println("Using Iterator remove");
        while (itr.hasNext()) {
            Object x = itr.next();

            if ((int) x % 10 == 0) {
                itr.remove();
            } else {
                System.out.print(x + " ");
            }
        }
        // like this we have set , remove, add...
        // using iterator the original array list also modifies.
        System.out.print(al);
    }
}
