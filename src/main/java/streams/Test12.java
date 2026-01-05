package streams;

import java.io.PrintStream;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Test12 {

    public static void main(String[] args) {
        BiConsumer<PrintStream,String> consumer=PrintStream::println;
        consumer.accept(new PrintStream(System.out),"hello rahul");
    }
}
