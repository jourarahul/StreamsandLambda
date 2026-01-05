package streams;

import java.util.function.BiFunction;

public class Sample {

    public static void main(String[] args) {
          TriFunction<Sample,Integer,Integer,Integer> function=Sample::sum;
        Integer apply = function.apply(new Sample(), 10, 20);
        System.out.println(apply);

    }

    int sum(int a, int b){
        return a+b;
    }
}
