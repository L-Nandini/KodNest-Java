package track.Collections.Dequeue;

import java.util.*;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        // Least element gets the high priority
        PriorityQueue pq = new PriorityQueue();
        pq.add(10);
        pq.add(20);
        pq.add(30);
        System.out.println(pq);
        pq.add(90);
        pq.add(50);
        System.out.println(pq);
        pq.add(5);
        pq.add(45);
        System.out.println(pq);
        pq.add(1);
        System.out.println(pq);
    }
}
