package track.Collections.Dequeue;

import java.util.ArrayDeque;

public class ArrayDq {
    public static void main(String[] args) {
        ArrayDeque ad = new ArrayDeque<>();
        ad.add(10);
        ad.add(20);
        ad.add(30);
        System.out.println(ad);
        ad.addFirst(99);
        ad.addFirst(88);
        ad.addFirst(77);
        System.out.println(ad);
        System.out.println(ad.remove());

    }
}