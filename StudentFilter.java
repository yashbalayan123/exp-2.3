import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " | Marks: " + marks;
    }
}

public class StudentFilter {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Kiran", 82),
            new Student("Rohit", 68),
            new Student("Megha", 91),
            new Student("Suresh", 74),
            new Student("Anjali", 88)
        );

        System.out.println("Students scoring > 75 sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted((s1, s2) -> Double.compare(s2.marks, s1.marks))
                .map(s -> s.name)
                .forEach(System.out::println);
    }
}