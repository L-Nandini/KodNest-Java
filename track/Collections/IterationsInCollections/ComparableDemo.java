package track.Collections.IterationsInCollections;

import java.util.*;

class Students implements Comparable<Students> {
    int rollno;
    String name;
    double marks;

    Students(int rollno, String name, Double marks) {
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Students obj) {
        if (this.rollno > obj.rollno)
            return 1;
        else if (this.rollno < obj.rollno)
            return -1;
        else
            return 0;
    }

    // Alternate way without if else
    // ascending order
    // @Override
    // public int compareTo(Students obj) {
    // return this.rollno - obj.rollno;
    // }

    // Decending order
    // @Override
    // public int compareTo(Students obj) {
    // return obj.rollno - this.rollno;
    // }

    // To print the object data instead of object addresss we use toString
    @Override
    public String toString() {
        return rollno + " " + name + " " + marks;
    }

}

public class ComparableDemo {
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
