package streams;

import java.util.ArrayList;

public class Test16 {

    public static void main(String[] args) {
        int i=10;

        // this is called boxing (we are converting a primitive type integer value to a wrapper class or object type)
        Integer integer=Integer.valueOf(i);
        System.out.println(integer);

        int a=10;
        // this process is called autoboxing as compiler converts it internally i.e Integer.valueOf(a)
        Integer integer1=a;
        System.out.println(integer1);

        ArrayList<Integer> arrayList=new ArrayList<>();
        arrayList.add(1); // here also autoboxing  because we are adding 1 so compiler doing autoboxing by itself al..add(Integer.valueOf(1))


        Integer b=arrayList.get(0); // this is also called unboxing
        System.out.println(b);

        int c=arrayList.get(0); // this is called auto unboxing (converting an integer object to respective primitive int value )
        System.out.println(c);



    }
}
