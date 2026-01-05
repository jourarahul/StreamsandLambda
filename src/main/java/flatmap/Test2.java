package flatmap;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test2 {

    public static void main(String[] args) {

        List<Integer>  integerList= Arrays.asList(1,2,3,4,5,6,7,8);
        Stream<Integer> streamOfIntegers = integerList.stream();
          /*    Stream<String> stringStream=  streamOfIntegers.map(new Function<Integer, String>() {
                    @Override
                    public String apply(Integer inputValue) {
                        return "value is "+inputValue;
                    }
                });
        List<String> listOfString = stringStream.collect(Collectors.toList());
        System.out.println(listOfString);*/
        List<String> listOfString=  streamOfIntegers.map((Integer inputValue)-> "value is "+inputValue).collect(Collectors.toList());
      //  List<String> listOfString = stringStream.collect(Collectors.toList());
        System.out.println(listOfString);
    }
}
