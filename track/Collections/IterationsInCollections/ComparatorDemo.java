package track.Collections.IterationsInCollections;

import java.util.*;

class StudentComparator {
    int rollno;
    String name;
    double marks;

    StudentComparator(int rollno, String name, Double marks) {
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
    }

    // To print the object data instead of object addresss we use toString
    @Override
    public String toString() {
        return rollno + " " + name + " " + marks;
    }

}

class SortHelper implements Comparator<StudentComparator> {
    @Override
    public int compare(StudentComparator obj1, StudentComparator obj2) {
        return obj1.rollno - obj2.rollno;
        // For descending order
        // return obj2.rollno - obj2.rollno;
    }
}

public class ComparatorDemo {
    public static void main(String[] args) {
        Students s1 = new Students(11, "Ram", 90.2);
        Students s2 = new Students(13, "Sita", 89.92);
        Students s3 = new Students(12, "Lakshman", 89.12);

        ArrayList al = new ArrayList<>();
        al.add(s1);
        al.add(s2);
        al.add(s3);

        System.out.println("Before\n" + al);
        Collections.sort(al);
        System.out.println("After\n" + al);

    }
}
