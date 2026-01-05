package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;

public class Test8 {
    public static void main(String[] args) {
        List<Integer> integersList = Arrays.asList(8, 5, 3, 2, 10, 4, 1);

        Consumer<List<Integer>> sortingLogic= Collections::sort;

        sortingLogic.accept(integersList);
        System.out.println(integersList);

        BiFunction<Integer,Integer,Integer> sumFeature=Integer::sum;

        Integer sum = sumFeature.apply(10, 20);
        System.out.println(sum);

        BiPredicate<String,String> checkIfTwoStringsAreEqual= Objects::equals;

        boolean result = checkIfTwoStringsAreEqual.test("Rahul", "Rahul");

        System.out.println(result);

        Consumer<String> printLogic=System.out::println;
        printLogic.accept("Hello bro");

        IUpperCase iUpperCase=new IUpperCase() {
            @Override
            public String convertToUpperCase(String str) {
                return str.toUpperCase();
            }
        };

        String s = iUpperCase.convertToUpperCase("hello");
        System.out.println(s);

        IUpperCase iUpperCase1=(str -> str.toUpperCase());
        String s1 = iUpperCase.convertToUpperCase("world");
        System.out.println(s1);

        IUpperCase iUpperCase2=String::toUpperCase;
        String s2 = iUpperCase2.convertToUpperCase("rahul");
        System.out.println(s2);




    }
}
