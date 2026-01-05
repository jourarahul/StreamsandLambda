package streams;

import java.util.ArrayList;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Test13 {

    public static void main(String[] args) {


        ArrayList<Integer> arrayList=new ArrayList<>();

        BiConsumer<ArrayList,Integer> biConsumer=ArrayList::add;
        biConsumer.accept(arrayList,20);
        System.out.println(arrayList);

        BiFunction<ArrayList<Integer>,Integer,Boolean> binFun=ArrayList::add;
        Boolean isAdded = binFun.apply(arrayList, 10);
        System.out.println(isAdded);
    }
}
