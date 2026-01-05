package streams;

public class SumTest {
    public static void main(String[] args) {
        Isum isum=new Isum() {
            @Override
            public int sum(int value1, int value2) {
                return value1+value2;
            }
        };

        int sum = isum.sum(10, 10);
        System.out.println("printing sum: "+sum);

        Isum isumLamdaway=(value1,value2)->  value1+value2;

        int sum1 = isumLamdaway.sum(50, 50);

        System.out.println("Printing the sum in lambda way "+sum1);


        Isum isum1=SumTest::addition;
        int sum2 = isum1.sum(100, 100);
        System.out.println("printing sum method reference way :" +sum2);

        Isum isum2=Integer::sum;
        /*(a,b)->{
            return Integer.sum(a,b)
        };*/
        int sum3 = isum2.sum(1000, 1000);
        System.out.println("printing sum method reference way :" +sum3);

    }


    public static int addition(int value1, int value2){
        return value1+value2;
    }
}
