package streams;


import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;
import java.util.function.Function;

public class Test15 {

    public static void main(String[] args) {
        List<String> stringList = Arrays.asList("rahul", "joura", "tania", "sharma");

        Function<Employee,String> employeeStringFunction=employee->{return employee.getName();};
        String john = employeeStringFunction.apply(new Employee(1, "john"));
        System.out.println(john);
        /*Consumer<String> stringConsumer=(name)-> System.out.println(name);
        stringList.stream().forEach(stringConsumer);*/

       /* Consumer<String> stringConsumer=System.out::println;
        stringList.stream().forEach(stringConsumer);
*/
        stringList.stream().forEach(System.out::println);



        //Function<String,Employee> stringEmployeeFunction=(string)-> { return new Employee(string); };

        Function<String,Employee> stringEmployeeFunction=Employee::new;

        Employee employee = stringEmployeeFunction.apply("Rahul");

        System.out.println(employee);

        stringList.stream()
                .map(s-> new Employee(s))
                .forEach(System.out::println);

        //another way
        stringList.stream()
                .map(Employee::new)
                .map(employee1 -> {
                    employee1.setId(ThreadLocalRandom.current().nextInt(1,100));
                    return employee1;
                })
                .map(e->{
                    return e.getName();
                })
                .forEach(System.out::println);



    }
}
