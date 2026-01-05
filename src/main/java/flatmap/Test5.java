package flatmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test5 {

    public static void main(String[] args) {
        Student1 abhi = new Student1("abhilash", Arrays.asList(12345, 43244), Arrays.asList("abhi", "guddu"));
        Student1 Rakesh = new Student1("Rakesh", Arrays.asList(11111, 44444), Arrays.asList("papu", "roku"));
        Student1 Joe = new Student1("Joe", Arrays.asList(22222, 33333), Arrays.asList("joesh"));

        List<Student1> studentList = new ArrayList<>();
        studentList.add(abhi);
        studentList.add(Rakesh);
        studentList.add(Joe);

        // input [abhi,rakesh,joe]
        // output [4,5,4,4,5] // count the length count of nick names

        Stream<List<Integer>> listStream = studentList.stream().map(new Function<Student1, List<Integer>>() {
            @Override
            public List<Integer> apply(Student1 student1) {
                List<String> nickNames = student1.getNickNames();
                List<Integer> outputList = new ArrayList<>();
                for (String s : nickNames) {
                    int length = s.length();
                    outputList.add(length);
                }
                return outputList;
            }
        });

        Stream<Integer> objectStream = listStream.flatMap(new Function<List<Integer>, Stream<Integer>>() {
            @Override
            public Stream<Integer> apply(List<Integer> integers) {
                return integers.stream();
            }
        });

        List<Integer> collect = objectStream.collect(Collectors.toList());
        System.out.println(collect);
    }



}
