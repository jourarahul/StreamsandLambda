package streams;

import java.util.Comparator;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public class Test6 {

    public static void main(String[] args) {
        Stream.iterate(0, new UnaryOperator<Integer>() {
                                        @Override
                                        public Integer apply(Integer integer) {
                                            return integer + 1;
                                        }
                                    })
                        .limit(20)
           .forEach(i-> System.out.println(i));

        Stream.iterate(0,i->i+1)
                .limit(20)
                .sorted(Comparator.reverseOrder())
                .forEach(n-> System.out.println(n));
    }
}
