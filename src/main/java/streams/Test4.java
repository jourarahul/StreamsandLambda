package streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Test4 {


    public static void main(String[] args) {
        Integer[] numbers={1,2,3,4,5,6,7,8,9,10};
        Stream<Integer> stream = Arrays.stream(numbers);
        List<Integer> listNumbers = Arrays.asList(numbers);

       /* for(Integer number:numbers){
            if(number>5){
                System.out.println(number);
            }
        }*/

        Test4 test4=new Test4();


        listNumbers.stream()
                .filter(n->n>5).
                map(number->{
                 switch (number){
                     case 1: return "one";
                     case 2: return "two";
                     case 3: return "three";
                     case 4: return "four";
                     case 5: return "five";
                     case 6: return "six";
                     case 7: return "seven";
                     case 8: return "eight";
                     case 9: return "nine";
                     case 10: return "ten";
                 }
                 return "numbers in word not available";
                }).
                forEach(a-> System.out.println(a));




        //listNumbers.stream().map(numbers1->numbers1>5).forEach(n-> System.out.println(n));

    }
    public String hello(Integer integer){
        if(integer==6){
            return "SIX";
        }
        return "";
    }
}
