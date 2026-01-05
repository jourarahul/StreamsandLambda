package parallelstream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

public class Test3 {

    public static void main(String[] args) {
        ArrayList<Integer> integerArrayList=new ArrayList<>();
        integerArrayList.addAll(Arrays.asList(1,2,3,4,5,6,7,8,9,10));

        // to maintain order , we can use forEachOrdered
        integerArrayList.stream()
                .parallel()
                .map(no->no*2)
                .filter(number->number<5000)
                .forEachOrdered(n-> System.out.println(n));

    }
}
