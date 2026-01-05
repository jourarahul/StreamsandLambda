package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Test5 {

    public static void main(String[] args) {
        // print the first 2 students Name whose age is greater than 25

        List<Student> studentList = getStudentList();

        //Stream<Student> studentStream = studentList.stream().filter(student -> student.getAge() > 25);

        //Stream<Student> limit = studentStream.limit(2);
        //limit.forEach(s-> System.out.println(s.getStudentName()));

       // Stream<Student> limit = studentStream.limit(2);

        //limit.map(student -> student.getStudentName()).forEach(s -> System.out.println(s));

        getStudentList().stream().
                filter(student -> student.getAge()>25).
                map(student -> student.getStudentName()).
                limit(2).
                forEach(s -> System.out.println(s));

       // studentStream.map(student -> student.getStudentName()).forEach(s-> System.out.println(s));
    }

    public static List<Student> getStudentList() {

        ArrayList<Student> studentList = new ArrayList<>();

        Student Rahul = new Student(1, "Rahul", 7878, 32);
        Student Jatin = new Student(2, "Jatin", 788, 38);
        Student Abhilash = new Student(3, "Abhilash", 778, 22);
        Student Karan = new Student(4, "Karan", 878, 20);

        Student rakesh = new Student(5, "Rakesh", 78, 30);

        studentList.add(Rahul);
        studentList.add(Jatin);
        studentList.add(Abhilash);
        studentList.add(Karan);
        studentList.add(rakesh);

        return studentList;

    }
}
