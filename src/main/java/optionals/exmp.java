package optionals;

import java.util.Optional;

public class exmp {

    public static void main(String[] args) {
        String email = null;
        Optional<String> optEmail=Optional.ofNullable(email);
        optEmail.ifPresent(a-> System.out.println(a));

        Optional<Integer> age = Optional.of(25);
        age.filter(a->a>18).ifPresent(a-> System.out.println("Eligible"));

        String name = "rahul";
        Optional<String> name1 = Optional.ofNullable(name);
        String s = name1.orElseGet(() -> getDefaultName());
        System.out.println(s);


    }

    static String getDefaultName(){
        System.out.println("Default called");
        return "Guest";

    }


}
