package streams;

public class Test9 {

    public static void main(String[] args) {

      /*  Test9 test9=new Test9();
        Isum isum=test9::add;*/

        Isum  isum=new Test9()::add;
        int sum = isum.sum(10, 20);
        System.out.println(sum);

        // another way to invoke non-static method
        IAddition iAddition=Test9::add; // new Test9().add(20,20)
        int add = iAddition.add(new Test9(), 20, 20);
        System.out.println(add);


    }

    int add(int a, int b){
        return a+b;
    }
}
