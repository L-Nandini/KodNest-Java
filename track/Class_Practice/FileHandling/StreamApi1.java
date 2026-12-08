package track.Class_Practice.FileHandling;

import java.util.*;

public class StreamApi1 {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(78);
        marks.add(89);
        marks.add(76);
        marks.add(87);
        System.out.println(marks);

        // filterhelps to apply any conditions in short way
        marks.stream()
                .filter(mark -> mark > 50)
                .forEach(mark -> System.out.println(mark));

        // using map we just transform the data it wont effect the original ting
        marks.stream().map(mark -> mark + 5)
                .forEach(mark -> System.out.println(mark));

        // forEach to iterate and traverse
        marks.stream()
                .filter(mark -> mark >= 85)
                .map(mark -> mark + 5)
                .forEach(mark -> System.out.println(mark));
        System.out.println(marks);
    }
}
