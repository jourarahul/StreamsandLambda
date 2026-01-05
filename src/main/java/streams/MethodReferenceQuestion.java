package streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class MethodReferenceQuestion {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("rahul", "tania", "amit");

        // TODO:
        // 1. Convert each name to uppercase using method reference
        // 2. Print each name using method reference


        names.stream().map(s->s.toUpperCase()).forEach(s1-> System.out.println(s1));

        names.stream().map(String::toUpperCase).forEach(System.out::println);

        String name = "RAHUL";

        Function<String,String> function= (s)->s.toLowerCase();
        String apply = function.apply(name);
        System.out.println(apply);

        Function<String,String> function1=String::toLowerCase;
        String apply1 = function1.apply(name);
        System.out.println(apply1);

        String s = "";
        Predicate <String> predicate=(s1->s1.isEmpty());
        boolean test = predicate.test(s);
        System.out.println(test);

        Predicate <String> predicate1=String::isEmpty;

        System.out.println(predicate1.test(s));

        String msg = "Method Reference is easy";

        Consumer<String> stringConsumer=(s2-> System.out.println(s2));
        stringConsumer.accept(msg);

        Consumer<String> stringConsumer1=(System.out::println);
        stringConsumer1.accept(msg);


        Function<String,Employee> employeeStringFunction=Employee::new;
        employeeStringFunction.apply("rahul");

        BiFunction<Integer,Integer,Integer> integerIntegerIntegerBiFunction =Math::max;
        Integer apply2 = integerIntegerIntegerBiFunction.apply(10, 20);
        System.out.println(apply2);

        List<String> list = Arrays.asList("java", "spring", "boot");

        list.stream().map(len->{return len.length();}).forEach(acr-> System.out.println(acr));

        list.stream().map(String::length).forEach(System.out::println);
    }
}
