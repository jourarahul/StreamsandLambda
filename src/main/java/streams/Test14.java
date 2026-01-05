package streams;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class Test14 {

    public static void main(String[] args) {
        /*Supplier<Employee> employeeSupplier = ()->{
            return new Employee();
        };*/

        // using method reference

        Supplier<Employee> employeeSupplier= Employee::new;
        Employee employee=employeeSupplier.get();
        System.out.println(employee);

        Function <Integer,Employee> employeeConstructorFunction1arg= Employee::new;
        Employee employee1 = employeeConstructorFunction1arg.apply(10);
        System.out.println(employee1);

        BiFunction<Integer,String,Employee> integerStringEmployeeBiFunction=Employee::new;
        Employee rahul = integerStringEmployeeBiFunction.apply(10, "Rahul");
        System.out.println(rahul);


    }
}
