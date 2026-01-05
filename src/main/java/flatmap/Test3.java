package flatmap;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test3 {

    public static void main(String[] args) {
         // input : ["hello world","selenium express", "hi baby"]
        // output : [hello, world,selenium,express,hi,baby]

        List<String> stringList= Arrays.asList("hello world","selenium express", "hi baby");

       /* Stream<String> streamOfString = stringList.stream();


                        Stream<String> outputStream= streamOfString.flatMap(new Function<String, Stream<String>>() {
                           @Override
                           public Stream<String> apply(String str) {
                               String[] stringArray = str.split(" ");
                               List<String> outputList = Arrays.asList(stringArray);
                               Stream<String> streamOfStrings = outputList.stream();
                               return streamOfStrings;
                           }
                       });


        List<String> falttenedList = outputStream.collect(Collectors.toList());
        System.out.println(falttenedList);*/

        List<String> collect = stringList.stream()
                .flatMap(str -> Arrays.stream(str.split(" ")))
                .collect(Collectors.toList());
        System.out.println(collect);


    }
}
