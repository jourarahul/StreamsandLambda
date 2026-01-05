package streams;

import java.util.stream.Stream;

public class Test7 {

    public static void main(String[] args) {
        Stream<String> words = Stream.of("joe", "robin","hello", "robin", "abc");

        words.skip(3).forEach(s-> System.out.println(s));

        Stream<String> words1 = Stream.of("joe", "robin","hello", "robin", "abc","joe","joe");
        words1.distinct().forEach(s1-> System.out.println(s1));


    }
}
