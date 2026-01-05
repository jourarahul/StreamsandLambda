package parallelstream;

import streams.Student;

import java.util.ArrayList;
import java.util.List;

public class Test2 {

    public static void main(String[] args) {


        getStudentList().stream().parallel()
                .filter(student ->{
                    System.out.println("filter: applying filter on student "+student.getStudentName() +" processed by thread"+Thread.currentThread().getName());
                    return student.getAge()>25;} )
                .map(student -> {
                    System.out.println("Mapping: applying map on student "+student.getStudentName() +" processed by thread"+Thread.currentThread().getName());
                    return student.getStudentName();})
                .forEach(student ->
                        {
                            System.out.println("Printing:  "+student +" processed by thread"+Thread.currentThread().getName());
                System.out.println(student);});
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
