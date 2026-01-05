package optionals;

public class Optional {

    public static void main(String[] args) {
        java.util.Optional<String> opt = java.util.Optional.of("Java");
        System.out.println(opt.get());

        String name = null;
        java.util.Optional<String> opt1 = java.util.Optional.ofNullable(name);

        java.util.Optional<String> opt2 = java.util.Optional.of("Rahul");
        opt2.ifPresent(val -> System.out.println(val.length()));

        java.util.Optional<Integer> opt3 = java.util.Optional.of(10);

        opt3.filter(n -> n > 20)
                .ifPresent(System.out::println);

        java.util.Optional<String> opt4 = java.util.Optional.empty();
        System.out.println(opt4.orElse(null));

        java.util.Optional<String> opt5 = java.util.Optional.of("java");

        String result = opt5
                .filter(s -> s.length() > 5)
                .map(String::toUpperCase)
                .orElse("DEFAULT");

        System.out.println(result);





    }
}
