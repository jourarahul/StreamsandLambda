package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Test3 {

    public static void main(String[] args) {
        Student Rahul=new Student(1,"Rahul",7878,32);
        Student Jatin=new Student(2,"Jatin",788,38);
        Student Abhilash=new Student(3,"Abhilash",778,22);
        Student Karan=new Student(4,"Karan",878,20);

        List<Student> studentList = Arrays.asList(Rahul, Jatin, Abhilash, Karan);

        Stream<Student> stream = studentList.stream();

        stream.forEach(student -> System.out.println(student));
    }
}
