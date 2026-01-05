package streams;

public class PrintTest {

    public static void main(String[] args) {
        IPrint iPrint=(str -> {System.out.println(str);});

        iPrint.printData("Hello");


        IPrint iPrint1=PrintTest::print;
        iPrint1.printData("world");
    }

    public static void print(String s){
        System.out.println(s);
    }
}
