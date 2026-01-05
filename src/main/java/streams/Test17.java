package streams;

import java.io.Serializable;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test17 {

    public static void main(String[] args) {


        Stream<Integer> integerStream = Stream.of(1, 2, 3, 4, 5,6,7,8,9,10);

        IntStream intStream=IntStream.of(1, 2, 3, 4, 5,6,7,8,9,10); // by this way it will be primitive  int and it will occupy less memory
       // intStream.forEach(System.out::println);
        int sum = intStream.sum();
        System.out.println(sum);


       /* Optional<Integer> result = integerStream.reduce(new BinaryOperator<Integer>() {
            @Override
            public Integer apply(Integer integer1, Integer integer2) {
                return integer1 + integer2;
            }
        });*/

       /* Optional<Integer> result = integerStream.reduce(( integer1,  integer2)->  integer1 + integer2);*/

        Optional<Integer> result = integerStream.reduce(Integer::sum);
        if(result.isPresent()){
            System.out.println(result.get());
        }

       /* Integer reduce = integerStream.reduce(0, (a, b) -> a + b);
        System.out.println(reduce);*/


        // how reduce works
        // reducing all into one values
     /*   integer1,integer2
        1,2,3,4,5,6,7,8,10
        3,3,4,5,6,7,8,9,10
        6,4,5,6,7,8,9,10
        10,5,6,7,8,9,10
        15,6,7,8,9,10
        21,7,8,9,10
        28,8,9,10
        36,9,10
        45,10
        55*/


    }
}
