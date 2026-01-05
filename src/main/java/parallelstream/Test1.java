package parallelstream;

import streams.Student;

import java.util.ArrayList;
import java.util.List;

public class Test1 {

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();
        getStudentList().stream().forEach(student -> System.out.println(student));
        long endTime=System.currentTimeMillis();
        System.out.println("Time taken by sequential stream "+ (endTime-startTime));

        System.out.println("*****************************************");

        long startTime1 = System.currentTimeMillis();
        getStudentList().stream().
                parallel().
                forEach(student -> System.out.println(student));
        long endTime1=System.currentTimeMillis();

        System.out.println("Time taken by parallel stream "+ (endTime1-startTime1));

        // order will be maintained in a sequential stream, but not in parallel stream.
        // eg . the way you insert the order ,you will get in the same way in sequential but not in parallel


    }

    public static List<Student> getStudentList(){
        List<Student> students = new ArrayList<>();

        students.add(new Student(1, "Rahul", 7878, 32));
        students.add(new Student(2, "Jatin", 788, 38));
        students.add(new Student(3, "Abhilash", 778, 22));
        students.add(new Student(4, "Karan", 878, 20));
        students.add(new Student(5, "Amit", 650, 25));
        students.add(new Student(6, "Rohit", 720, 27));
        students.add(new Student(7, "Neha", 810, 23));
        students.add(new Student(8, "Pooja", 690, 24));
        students.add(new Student(9, "Ankit", 755, 26));
        students.add(new Student(10, "Priya", 830, 21));
        students.add(new Student(11, "Sahil", 710, 28));
        students.add(new Student(12, "Simran", 845, 22));
        students.add(new Student(13, "Vikas", 600, 30));
        students.add(new Student(14, "Nitin", 770, 29));
        students.add(new Student(15, "Riya", 890, 20));

        return students;
    }
}
