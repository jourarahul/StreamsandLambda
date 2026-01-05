package parallelstream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test5 {

    public static void main(String[] args) {
        ArrayList<Integer> integerArrayList=new ArrayList<>();

        List<Integer> integersList=Stream.iterate(0, no->no+1).parallel().limit(20).collect(Collectors.toList());

        // all threads will create a new arraylist and then combines the result in single arraylist
        System.out.println(integersList);
        System.out.println(integersList.size());

    }
}
