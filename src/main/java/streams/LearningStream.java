package streams;

import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class LearningStream {

    public static void main(String[] args) {

        Supplier<String>  supplier=new Supplier<String>() {
            @Override
            public String get() {
                return "helloworld";
            }
        };






        Consumer consumer=new Consumer() {
            @Override
            public void accept(Object o) {
                System.out.println(o);
            }
        };

        Stream<String> streamsOfString = Stream.generate(supplier);
        
        //Stream.generate(()->"helloworld");

       streamsOfString.forEach(consumer);

       streamsOfString.forEach(s-> System.out.println(s) );

       //   Stream.generate(()->"helloabc").forEach(a-> System.out.println(a));



    }
}
