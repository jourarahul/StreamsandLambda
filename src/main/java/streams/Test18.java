package streams;

import java.util.Arrays;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test18 {

    public static void main(String[] args) {
        Stream<Integer> integerStream = Stream.of(1, 2, 3, 4, 5,6,7,8,9,10);

        // convert stream to int stream
/*
        IntStream intStream = integerStream.mapToInt(new ToIntFunction<Integer>() {
            @Override
            public int applyAsInt(Integer value) {
                return value;
            }
        });*/


        /*IntStream intStream = integerStream.mapToInt(value-> value);*/

       // IntStream intStream = integerStream.mapToInt(( value)-> value);

        IntStream intStream = integerStream.mapToInt(Integer::intValue);
        int sum = intStream.sum();
        System.out.println(sum);

        //convert intstream to stream of Integers

        IntStream intStream1 = IntStream.rangeClosed(0, 10); // it will just simply create the streams
       // intStream1.forEach(System.out::println);


        intStream1.
                boxed().
                map(no->{return no.hashCode();}).
                forEach(hashcode-> System.out.println(hashcode));

        Integer[] integers=new Integer[]{1,2,3,4,5,6,7,8};
        Stream<Integer> stream = Arrays.stream(integers);


        int[] integer=new int[]{1,2,3,4,5,6,7,8};
        IntStream intStream444=Arrays.stream(integer);


        // using th boxed() we can convert int to stream of Integers


    }
}
