package parallelstream;

import java.util.stream.LongStream;

public class Test4 {

    public static void main(String[] args) {

        // when to use parallel stream
       long startTime= System.currentTimeMillis();
        long sum = LongStream.rangeClosed(0, 1000000000).sum();
        System.out.println("time taken by sequential " + (System.currentTimeMillis()-startTime));
        System.out.println(sum);

        long startTime1= System.currentTimeMillis();
        long sum1=LongStream.rangeClosed(0,1000000000).parallel().sum();
        System.out.println("time taken by parallel "  + (System.currentTimeMillis()-startTime1));
        System.out.println(sum1);
       // longStream.forEach(n-> System.out.println(n));

        //parallel processing comes useful when we are processing only large set of data
    }
}
