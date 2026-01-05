package flatmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test4 {

    public static void main(String[] args) {
        Student abhi=new Student("abhilash", Arrays.asList(12345,43244));
        Student Rakesh=new Student("Rakesh",Arrays.asList(11111,44444));
        Student Joe=new Student("Joe",Arrays.asList(22222,33333));

        List<Student> studentList=new ArrayList<>();
        studentList.add(abhi);
        studentList.add(Rakesh);
        studentList.add(Joe);

        Stream<List<Integer>> streamOfPhoneNumbersList=studentList.stream().map(new Function<Student, List<Integer>>() {
            @Override
            public List<Integer> apply(Student student) {
                List<Integer> phoneNumbers = student.getPhoneNumbers();
                return phoneNumbers;
            }
        });

        Stream<Integer> integerSteam=streamOfPhoneNumbersList.flatMap(new Function<List<Integer>, Stream<Integer>>() {
            @Override
            public Stream<Integer> apply(List<Integer> listOfIntegers) {
                Stream<Integer> stream = listOfIntegers.stream();
                return stream;
            }
        });

        List<Integer> collect = integerSteam.collect(Collectors.toList());
        System.out.println(collect);
    }


}
