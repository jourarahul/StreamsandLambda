package streams;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Test11 {

    public static void main(String[] args) {
        String s1="Hello";
        String s2=" world";
        String result=s1.concat(s2);
        System.out.println(result);

        BiFunction<String,String,String> concatFn =String::concat; //rahul.concat("joura")
        String apply = concatFn.apply("rahul", " joura");
        System.out.println(apply);

         Function<String,String> function=String::toUpperCase;  // "joura".toUppercase();
        String joura = function.apply("joura");
        System.out.println(joura);

        String str="hello";
        Supplier<String> toUpperCase=str::toUpperCase;
        String s = toUpperCase.get();
        System.out.println(s);
    }
}
